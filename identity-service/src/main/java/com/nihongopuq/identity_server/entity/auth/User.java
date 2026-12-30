package com.nihongopuq.identity_server.entity.auth;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity(name = "AuthUser")
@Table(name = "users")
@Data
@NoArgsConstructor
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String username;
    private String password;
    private Boolean enabled;
    private String role;   // lưu dạng "ROLE_ADMIN" hoặc "ROLE_USER"

    // Lấy danh sách quyền
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role));
    }

    // isAccountNonExpired()	true	Tài khoản chưa hết hạn
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    // isAccountNonLocked()	true	Tài khoản không bị khóa
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    // isCredentialsNonExpired()	true	Thông tin xác thực chưa hết hạn
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    // isEnabled()	enabled	Tài khoản được kích hoạt hay không
    @Override
    public boolean isEnabled() {
        return enabled;
    }
}