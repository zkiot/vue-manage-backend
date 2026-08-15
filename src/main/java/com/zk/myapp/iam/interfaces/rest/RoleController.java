package com.zk.myapp.iam.interfaces.rest;

import com.zk.myapp.iam.application.RoleApplicationService;
import com.zk.myapp.iam.domain.model.Role;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/roles")
public class RoleController {
    private final RoleApplicationService roleApplicationService;

    public RoleController(RoleApplicationService roleApplicationService) {
        this.roleApplicationService = roleApplicationService;
    }

    @GetMapping
    public Map<String, Object> list() {
        List<RoleListItem> list = roleApplicationService.list().stream()
                .map(role -> {
                    List<String> permiss = roleApplicationService.permissions(role.getId()).stream()
                            .map(it -> it.getId().getMenuId())
                            .toList();
                    return new RoleListItem(role.getId(), role.getName(), role.getRoleKey(), role.isStatus(), permiss);
                }).toList();
        return Map.of("list", list, "pageTotal", list.size());
    }

    @PostMapping
    public Role create(@RequestBody @Valid SaveRoleRequest request) {
        return roleApplicationService.create(request.name(), request.key(), request.status());
    }

    @PutMapping("/{id}")
    public Role update(@PathVariable Long id, @RequestBody @Valid SaveRoleRequest request) {
        return roleApplicationService.update(id, request.name(), request.key(), request.status());
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        roleApplicationService.delete(id);
        return Map.of("message", "删除成功");
    }

    @PutMapping("/{id}/permissions")
    public Map<String, String> updatePermissions(@PathVariable Long id, @RequestBody @Valid SavePermissionsRequest request) {
        roleApplicationService.savePermissions(id, request.permiss());
        return Map.of("message", "权限保存成功");
    }

    public record SaveRoleRequest(
            @NotBlank(message = "角色名称不能为空") String name,
            @NotBlank(message = "角色标识不能为空") String key,
            boolean status
    ) {
    }

    public record SavePermissionsRequest(
            @NotNull(message = "权限不能为空") List<String> permiss
    ) {
    }

    public record RoleListItem(Long id, String name, String key, boolean status, List<String> permiss) {
    }
}
