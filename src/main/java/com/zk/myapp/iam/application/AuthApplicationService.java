package com.zk.myapp.iam.application;

import com.zk.myapp.iam.domain.model.Role;
import com.zk.myapp.iam.domain.model.User;
import com.zk.myapp.iam.domain.repository.RoleRepository;
import com.zk.myapp.iam.domain.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthApplicationService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthApplicationService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public LoginResult login(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("用户名或密码错误"));
        if (!user.isStatus() || !passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new IllegalArgumentException("用户名或密码错误");
        }
        String token = UUID.randomUUID().toString().replace("-", "");
        return new LoginResult(token, user.getId(), user.getUsername(), user.getRole().getRoleKey());
    }

    public User register(String username, String password, String email) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new IllegalArgumentException("用户名已存在");
        }
        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("邮箱已存在");
        }
        Role defaultRole = roleRepository.findByRoleKey("user")
                .orElseThrow(() -> new IllegalStateException("默认角色不存在"));
        User user = User.register(username, passwordEncoder.encode(password), email, null, defaultRole);
        return userRepository.save(user);
    }

    public void requestResetPasswordMail(String email) {
        userRepository.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("邮箱未注册"));
    }

    public record LoginResult(String token, Long userId, String username, String roleKey) {
    }
}
