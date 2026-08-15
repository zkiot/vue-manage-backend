package com.zk.myapp.iam.domain.repository;

import com.zk.myapp.iam.domain.model.Role;

import java.util.List;
import java.util.Optional;

public interface RoleRepository {
    List<Role> findAll();

    Optional<Role> findById(Long id);

    Optional<Role> findByRoleKey(String roleKey);

    Role save(Role role);

    void deleteById(Long id);
}
