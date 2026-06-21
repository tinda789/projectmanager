package com.manager.manager.security;

import com.manager.manager.model.User;
import com.manager.manager.model.Role;
import com.manager.manager.model.UserStatus;
import com.manager.manager.repository.UserRepository;
import com.manager.manager.repository.RoleRepository;
import com.manager.manager.repository.UserStatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserStatusRepository userStatusRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Tìm tài khoản người dùng trong MongoDB
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy tài khoản: " + username));

        // 2. Tìm tên Quyền hạn và Trạng thái tương ứng từ ID để nạp vào Security Context
        Role role = roleRepository.findById(user.getRoleId()).orElse(null);
        UserStatus status = userStatusRepository.findById(user.getStatusId()).orElse(null);

        String roleName = role != null ? role.getName() : "ROLE_EMPLOYEE";
        String statusCode = status != null ? status.getCode() : "ACTIVE";

        return new CustomUserDetails(user, roleName, statusCode);
    }
}
