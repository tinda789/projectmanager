package com.manager.manager.service.impl;

import com.manager.manager.dto.UserDTO;
import com.manager.manager.exception.BadRequestException;
import com.manager.manager.exception.ResourceNotFoundException;
import com.manager.manager.model.Role;
import com.manager.manager.model.UserStatus;
import com.manager.manager.model.User;
import com.manager.manager.repository.EmployeeRepository;
import com.manager.manager.repository.UserRepository;
import com.manager.manager.repository.RoleRepository;
import com.manager.manager.repository.UserStatusRepository;
import com.manager.manager.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final EmployeeRepository employeeRepository;
    private final RoleRepository roleRepository;
    private final UserStatusRepository userStatusRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public List<User> getAllUsers() { 
        return userRepository.findAll(); 
    }
    @Override
    public User createUser(UserDTO dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new BadRequestException("Tên tài khoản đã tồn tại!");
        }
        if (dto.getEmployeeId() != null) {
            if (!employeeRepository.existsById(dto.getEmployeeId())) {
                throw new ResourceNotFoundException("Không tìm thấy nhân viên liên kết!");
            }
            if (userRepository.existsByEmployeeId(dto.getEmployeeId())) {
                throw new BadRequestException("Nhân viên này đã được cấp tài khoản rồi!");
            }
        }

        // Tìm ID của quyền hạn tương ứng trong bảng roles (mặc định nếu trống là ROLE_EMPLOYEE)
        String inputRole = dto.getRole() != null ? dto.getRole() : "ROLE_EMPLOYEE";
        Role role = roleRepository.findByName(inputRole)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy quyền hạn: " + inputRole));

        // Tìm ID của trạng thái tương ứng trong bảng user_statuses (mặc định là ACTIVE)
        String inputStatus = dto.getStatus() != null ? dto.getStatus() : "ACTIVE";
        UserStatus status = userStatusRepository.findByCode(inputStatus)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy trạng thái: " + inputStatus));

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setEmployeeId(dto.getEmployeeId());
        user.setRoleId(role.getId());       // 🌟 ĐÃ SỬA: Gán ID của Role
        user.setStatusId(status.getId());   // 🌟 ĐÃ SỬA: Gán ID của Status
        return userRepository.save(user);
    }

    @Override
    public User updateUser(String id, UserDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tài khoản cần cập nhật!"));

        // 🌟 LOGIC MỚI: Cho phép cập nhật / gắn bổ sơ nhân viên vào tài khoản sau này
        if (dto.getEmployeeId() != null) {
            String newEmpId = dto.getEmployeeId().trim();
            
            if (newEmpId.isEmpty() || "null".equals(newEmpId)) {
                user.setEmployeeId(null); // Cho phép gỡ liên kết nếu truyền chuỗi trống
            } else {
                // 1. Kiểm tra xem hồ sơ nhân viên mới này có tồn tại trong MongoDB không
                if (!employeeRepository.existsById(newEmpId)) {
                    throw new ResourceNotFoundException("Không tìm thấy hồ sơ nhân viên liên kết!");
                }
                
                // 2. BẮT TRÙNG: Nếu đổi sang nhân viên khác, kiểm tra xem nhân viên mới này đã có tài khoản chưa
                // Chỉ kiểm tra nếu empId thay đổi so với empId cũ đang lưu trong DB
                if (!newEmpId.equals(user.getEmployeeId()) && userRepository.existsByEmployeeId(newEmpId)) {
                    throw new BadRequestException("Lỗi: Nhân viên này đã được cấp một tài khoản khác trong hệ thống rồi!");
                }
                
                user.setEmployeeId(newEmpId); // Đạt điều kiện -> Tiến hành gắn nhân viên vào tài khoản
            }
        }

        // Cập nhật Quyền hạn (Role) nếu có truyền vào
        if (dto.getRole() != null) {
            Role role = roleRepository.findByName(dto.getRole())
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy quyền hạn: " + dto.getRole()));
            user.setRoleId(role.getId());
        }

        // Cập nhật Trạng thái (Status) nếu có truyền vào
        if (dto.getStatus() != null) {
            UserStatus status = userStatusRepository.findByCode(dto.getStatus())
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy trạng thái: " + dto.getStatus()));
            user.setStatusId(status.getId());
        }
        
        // Cập nhật mật khẩu nếu có truyền vào
        if (dto.getPassword() != null && !dto.getPassword().trim().isEmpty()) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        return userRepository.save(user);
    }

    @Override
    public void deleteUser(String id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không tìm thấy tài khoản!");
        }
        userRepository.deleteById(id);
    }
}
