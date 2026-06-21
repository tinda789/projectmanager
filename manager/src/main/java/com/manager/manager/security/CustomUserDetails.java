package com.manager.manager.security;

import com.manager.manager.model.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.Collections;

public class CustomUserDetails implements UserDetails {
    private final User user;
    private final String roleName;   // 🌟 THÊM MỚI: Chuỗi quyền thực tế (Ví dụ: ROLE_ADMIN)
    private final String statusCode; // 🌟 THÊM MỚI: Chuỗi trạng thái thực tế (Ví dụ: ACTIVE)

    // Cập nhật lại Hàm khởi tạo nhận đầy đủ thông tin từ DB nạp vào
    public CustomUserDetails(User user, String roleName, String statusCode) {
        this.user = user;
        this.roleName = roleName;
        this.statusCode = statusCode;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // 🌟 ĐÃ SỬA: Sử dụng chuỗi tên quyền thực tế được nạp vào
        return Collections.singletonList(new SimpleGrantedAuthority(this.roleName));
    }

    @Override
    public String getPassword() { 
        return user.getPassword(); 
    }

    @Override
    public String getUsername() { 
        return user.getUsername(); 
    }

    @Override
    public boolean isAccountNonExpired() { 
        return true; 
    }

    @Override
    public boolean isAccountNonLocked() { 
        // 🌟 ĐÃ SỬA: Sử dụng chuỗi mã trạng thái thực tế
        return !"LOCKED".equals(this.statusCode); 
    }

    @Override
    public boolean isCredentialsNonExpired() { 
        return true; 
    }

    @Override
    public boolean isEnabled() { 
        // 🌟 ĐÃ SỬA: Sử dụng chuỗi mã trạng thái thực tế
        return "ACTIVE".equals(this.statusCode); 
    }
}
