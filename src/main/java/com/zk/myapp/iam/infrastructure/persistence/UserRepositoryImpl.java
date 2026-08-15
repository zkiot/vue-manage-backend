package com.zk.myapp.iam.infrastructure.persistence;

import com.zk.myapp.iam.domain.model.User;
import com.zk.myapp.iam.domain.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepositoryImpl implements UserRepository {
    private final JpaUserRepository jpaUserRepository;

    public UserRepositoryImpl(JpaUserRepository jpaUserRepository) {
        this.jpaUserRepository = jpaUserRepository;
    }

    @Override
    public Optional<User> findById(Long id) {
        return jpaUserRepository.findById(id);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return jpaUserRepository.findByUsername(username);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaUserRepository.findByEmail(email);
    }

    @Override
    public Page<User> findPage(String usernameLike, int page, int size) {
        PageRequest pageable = PageRequest.of(Math.max(page - 1, 0), Math.max(size, 1));
        if (usernameLike == null || usernameLike.isBlank()) {
            return jpaUserRepository.findAll(pageable);
        }
        return jpaUserRepository.findByUsernameContainingIgnoreCase(usernameLike.trim(), pageable);
    }

    @Override
    public User save(User user) {
        return jpaUserRepository.save(user);
    }

    @Override
    public void deleteById(Long id) {
        jpaUserRepository.deleteById(id);
    }
}
