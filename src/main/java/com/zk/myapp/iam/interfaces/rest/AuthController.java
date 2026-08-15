package com.zk.myapp.iam.interfaces.rest;

import com.zk.myapp.iam.application.AuthApplicationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthApplicationService authApplicationService;

    public AuthController(AuthApplicationService authApplicationService) {
        this.authApplicationService = authApplicationService;
    }

    @PostMapping("/login")
    public AuthApplicationService.LoginResult login(@RequestBody @Valid LoginRequest request) {
        return authApplicationService.login(request.username(), request.password());
    }

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody @Valid RegisterRequest request) {
        var user = authApplicationService.register(request.username(), request.password(), request.email());
        return Map.of("id", user.getId(), "username", user.getUsername(), "email", user.getEmail());
    }

    @PostMapping("/reset-password/email")
    public Map<String, String> resetPasswordByEmail(@RequestBody @Valid ResetPasswordRequest request) {
        authApplicationService.requestResetPasswordMail(request.email());
        return Map.of("message", "邮件发送成功");
    }

    public record LoginRequest(
            @NotBlank(message = "用户名不能为空") String username,
            @NotBlank(message = "密码不能为空") String password
    ) {
    }

    public record RegisterRequest(
            @NotBlank(message = "用户名不能为空") String username,
            @NotBlank(message = "密码不能为空") String password,
            @Email(message = "邮箱格式错误") @NotBlank(message = "邮箱不能为空") String email
    ) {
    }

    public record ResetPasswordRequest(
            @Email(message = "邮箱格式错误") @NotBlank(message = "邮箱不能为空") String email
    ) {
    }
}
