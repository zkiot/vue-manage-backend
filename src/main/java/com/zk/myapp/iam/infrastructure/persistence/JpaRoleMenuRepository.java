package com.zk.myapp.iam.infrastructure.persistence;

import com.zk.myapp.iam.domain.model.RoleMenu;
import com.zk.myapp.iam.domain.model.RoleMenuId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaRoleMenuRepository extends JpaRepository<RoleMenu, RoleMenuId> {
    List<RoleMenu> findByIdRoleId(Long roleId);

    void deleteByIdRoleId(Long roleId);
}
