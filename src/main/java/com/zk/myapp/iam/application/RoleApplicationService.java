package com.zk.myapp.iam.application;

import com.zk.myapp.iam.domain.model.Role;
import com.zk.myapp.iam.domain.model.RoleMenu;
import com.zk.myapp.iam.domain.model.RoleMenuId;
import com.zk.myapp.iam.domain.repository.RoleMenuRepository;
import com.zk.myapp.iam.domain.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleApplicationService {
    private final RoleRepository roleRepository;
    private final RoleMenuRepository roleMenuRepository;

    public RoleApplicationService(RoleRepository roleRepository, RoleMenuRepository roleMenuRepository) {
        this.roleRepository = roleRepository;
        this.roleMenuRepository = roleMenuRepository;
    }

    public List<Role> list() {
        return roleRepository.findAll();
    }

    public Role create(String name, String roleKey, boolean status) {
        if (roleRepository.findByRoleKey(roleKey).isPresent()) {
            throw new IllegalArgumentException("角色标识已存在");
        }
        return roleRepository.save(new Role(name, roleKey, status));
    }

    public Role update(Long id, String name, String roleKey, boolean status) {
        Role role = roleRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("角色不存在"));
        role.update(name, roleKey, status);
        return roleRepository.save(role);
    }

    public void delete(Long id) {
        roleMenuRepository.deleteByRoleId(id);
        roleRepository.deleteById(id);
    }

    public List<RoleMenu> permissions(Long roleId) {
        return roleMenuRepository.findByRoleId(roleId);
    }

    public void savePermissions(Long roleId, List<String> menuIds) {
        roleRepository.findById(roleId).orElseThrow(() -> new IllegalArgumentException("角色不存在"));
        roleMenuRepository.deleteByRoleId(roleId);
        List<RoleMenu> roleMenus = menuIds.stream()
                .map(menuId -> new RoleMenu(new RoleMenuId(roleId, menuId)))
                .toList();
        roleMenuRepository.saveAll(roleMenus);
    }
}
