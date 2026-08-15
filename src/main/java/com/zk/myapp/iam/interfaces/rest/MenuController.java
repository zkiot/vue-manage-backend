package com.zk.myapp.iam.interfaces.rest;

import com.zk.myapp.iam.application.MenuApplicationService;
import com.zk.myapp.iam.domain.model.Menu;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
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
@RequestMapping("/api/menus")
public class MenuController {
    private final MenuApplicationService menuApplicationService;

    public MenuController(MenuApplicationService menuApplicationService) {
        this.menuApplicationService = menuApplicationService;
    }

    @GetMapping
    public Map<String, Object> list() {
        List<Menu> list = menuApplicationService.list();
        return Map.of("list", list, "pageTotal", list.size());
    }

    @PostMapping
    public Menu create(@RequestBody @Valid SaveMenuRequest request) {
        return menuApplicationService.create(
                request.id(),
                request.pid(),
                request.title(),
                request.index(),
                request.icon(),
                request.permiss(),
                request.sortOrder(),
                request.status()
        );
    }

    @PutMapping("/{id}")
    public Menu update(@PathVariable String id, @RequestBody @Valid SaveMenuRequest request) {
        return menuApplicationService.update(
                id,
                request.pid(),
                request.title(),
                request.index(),
                request.icon(),
                request.permiss(),
                request.sortOrder(),
                request.status()
        );
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable String id) {
        menuApplicationService.delete(id);
        return Map.of("message", "删除成功");
    }

    public record SaveMenuRequest(
            @NotBlank(message = "菜单ID不能为空") String id,
            String pid,
            @NotBlank(message = "菜单名称不能为空") String title,
            @NotBlank(message = "路由路径不能为空") String index,
            String icon,
            String permiss,
            int sortOrder,
            boolean status
    ) {
    }
}
