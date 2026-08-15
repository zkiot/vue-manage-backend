package com.zk.myapp.iam.domain.repository;

import com.zk.myapp.iam.domain.model.User;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(Long id);

    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    Page<User> findPage(String usernameLike, int page, int size);

    User save(User user);

    void deleteById(Long id);
}
