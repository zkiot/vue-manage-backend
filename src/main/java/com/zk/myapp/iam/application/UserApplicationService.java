package com.zk.myapp.iam.application;

import com.zk.myapp.iam.domain.model.Role;
import com.zk.myapp.iam.domain.model.User;
import com.zk.myapp.iam.domain.repository.RoleRepository;
import com.zk.myapp.iam.domain.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserApplicationService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserApplicationService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Page<User> list(String username, int page, int size) {
        return userRepository.findPage(username, page, size);
    }

    public User create(String username, String password, String email, String phone, Long roleId) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new IllegalArgumentException("用户名已存在");
        }
        Role role = roleRepository.findById(roleId).orElseThrow(() -> new IllegalArgumentException("角色不存在"));
        User user = User.register(username, passwordEncoder.encode(password), email, phone, role);
        return userRepository.save(user);
    }

    public User update(Long id, String email, String phone, Long roleId, Boolean status, String password) {
        User user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("用户不存在"));
        Role role = roleRepository.findById(roleId).orElseThrow(() -> new IllegalArgumentException("角色不存在"));
        user.updateProfile(email, phone, role, status != null ? status : user.isStatus());
        if (password != null && !password.isBlank()) {
            user.changePassword(passwordEncoder.encode(password));
        }
        return userRepository.save(user);
    }

    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}
