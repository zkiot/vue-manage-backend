package com.zk.myapp.iam.interfaces.rest;

import com.zk.myapp.iam.application.UserApplicationService;
import com.zk.myapp.iam.domain.model.User;
import com.zk.myapp.shared.api.PageResult;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserApplicationService userApplicationService;

    public UserController(UserApplicationService userApplicationService) {
        this.userApplicationService = userApplicationService;
    }

    @GetMapping
    public PageResult<UserListItem> list(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<User> data = userApplicationService.list(name, page, size);
        List<UserListItem> list = data.getContent().stream().map(user -> new UserListItem(
                user.getId(),
                user.getUsername(),
                user.getPasswordHash(),
                user.getEmail(),
                user.getPhone(),
                user.getRole().getName(),
                user.getCreatedAt().toLocalDate().toString(),
                user.isStatus()
        )).toList();
        return new PageResult<>(list, data.getTotalElements(), page, size);
    }

    @PostMapping
    public Map<String, Object> create(@RequestBody @Valid CreateUserRequest request) {
        User user = userApplicationService.create(request.name(), request.password(), request.email(), request.phone(), request.roleId());
        return Map.of("id", user.getId(), "name", user.getUsername());
    }

    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable Long id, @RequestBody @Valid UpdateUserRequest request) {
        User user = userApplicationService.update(id, request.email(), request.phone(), request.roleId(), request.status(), request.password());
        return Map.of("id", user.getId(), "name", user.getUsername());
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        userApplicationService.delete(id);
        return Map.of("message", "删除成功");
    }

    public record CreateUserRequest(
            @NotBlank(message = "用户名不能为空") String name,
            @NotBlank(message = "密码不能为空") String password,
            @Email(message = "邮箱格式错误") @NotBlank(message = "邮箱不能为空") String email,
            String phone,
            @NotNull(message = "角色不能为空") Long roleId
    ) {
    }

    public record UpdateUserRequest(
            @Email(message = "邮箱格式错误") @NotBlank(message = "邮箱不能为空") String email,
            String phone,
            @NotNull(message = "角色不能为空") Long roleId,
            Boolean status,
            String password
    ) {
    }

    public record UserListItem(
            Long id,
            String name,
            String password,
            String email,
            String phone,
            String role,
            String date,
            boolean status
    ) {
    }
}
