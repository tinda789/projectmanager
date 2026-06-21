package com.manager.manager.config;

import com.manager.manager.model.Role;
import com.manager.manager.model.UserStatus;
import com.manager.manager.model.User;
import com.manager.manager.repository.RoleRepository;
import com.manager.manager.repository.UserStatusRepository;
import com.manager.manager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DatabaseInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserStatusRepository userStatusRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // 1. Khởi tạo danh mục các Quyền (Roles)
        if (roleRepository.count() == 0) {
            Role adminRole = new Role(); adminRole.setName("ROLE_ADMIN"); adminRole.setDescription("Quản trị viên hệ thống");
            roleRepository.save(adminRole);

            Role empRole = new Role(); empRole.setName("ROLE_EMPLOYEE"); empRole.setDescription("Nhân viên thường");
            roleRepository.save(empRole);
        }

        // 2. Khởi tạo danh mục các Trạng thái (Statuses)
        if (userStatusRepository.count() == 0) {
            UserStatus activeStatus = new UserStatus(); activeStatus.setCode("ACTIVE"); activeStatus.setDisplayName("Đang hoạt động");
            userStatusRepository.save(activeStatus);

            UserStatus lockedStatus = new UserStatus(); lockedStatus.setCode("LOCKED"); lockedStatus.setDisplayName("Đã khóa tài khoản");
            userStatusRepository.save(lockedStatus);
        }

        // 3. Khởi tạo tài khoản Admin tối cao liên kết ID chuẩn
        if (!userRepository.existsByUsername("admin")) {
            String adminRoleId = roleRepository.findByName("ROLE_ADMIN").orElseThrow().getId();
            String activeStatusId = userStatusRepository.findByCode("ACTIVE").orElseThrow().getId();

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123")); 
            admin.setEmployeeId(null);
            admin.setRoleId(adminRoleId);     // Gắn ID Role Admin
            admin.setStatusId(activeStatusId); // Gắn ID Status Active

            userRepository.save(admin);
            System.out.println(">>>>> HỆ THỐNG: Khởi tạo danh mục Role, Status và tài khoản Admin thành công!");
        }
    }
}
