package com.zk.myapp.iam.domain.repository;

import com.zk.myapp.iam.domain.model.RoleMenu;

import java.util.List;

public interface RoleMenuRepository {
    List<RoleMenu> findByRoleId(Long roleId);

    void deleteByRoleId(Long roleId);

    void saveAll(List<RoleMenu> roleMenus);
}
