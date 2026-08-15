package com.zk.myapp.iam.infrastructure.persistence;

import com.zk.myapp.iam.domain.model.Role;
import com.zk.myapp.iam.domain.repository.RoleRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class RoleRepositoryImpl implements RoleRepository {
    private final JpaRoleRepository jpaRoleRepository;

    public RoleRepositoryImpl(JpaRoleRepository jpaRoleRepository) {
        this.jpaRoleRepository = jpaRoleRepository;
    }

    @Override
    public List<Role> findAll() {
        return jpaRoleRepository.findAll();
    }

    @Override
    public Optional<Role> findById(Long id) {
        return jpaRoleRepository.findById(id);
    }

    @Override
    public Optional<Role> findByRoleKey(String roleKey) {
        return jpaRoleRepository.findByRoleKey(roleKey);
    }

    @Override
    public Role save(Role role) {
        return jpaRoleRepository.save(role);
    }

    @Override
    public void deleteById(Long id) {
        jpaRoleRepository.deleteById(id);
    }
}
