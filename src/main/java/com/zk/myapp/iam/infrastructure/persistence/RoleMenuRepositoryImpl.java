package com.zk.myapp.iam.infrastructure.persistence;

import com.zk.myapp.iam.domain.model.RoleMenu;
import com.zk.myapp.iam.domain.repository.RoleMenuRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RoleMenuRepositoryImpl implements RoleMenuRepository {
    private final JpaRoleMenuRepository jpaRoleMenuRepository;

    public RoleMenuRepositoryImpl(JpaRoleMenuRepository jpaRoleMenuRepository) {
        this.jpaRoleMenuRepository = jpaRoleMenuRepository;
    }

    @Override
    public List<RoleMenu> findByRoleId(Long roleId) {
        return jpaRoleMenuRepository.findByIdRoleId(roleId);
    }

    @Override
    @Transactional
    public void deleteByRoleId(Long roleId) {
        jpaRoleMenuRepository.deleteByIdRoleId(roleId);
    }

    @Override
    public void saveAll(List<RoleMenu> roleMenus) {
        jpaRoleMenuRepository.saveAll(roleMenus);
    }
}
