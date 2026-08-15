package com.zk.myapp.iam.infrastructure.bootstrap;

import com.zk.myapp.catalog.domain.model.TableItem;
import com.zk.myapp.catalog.infrastructure.persistence.JpaTableItemRepository;
import com.zk.myapp.iam.domain.model.Menu;
import com.zk.myapp.iam.domain.model.Role;
import com.zk.myapp.iam.domain.model.RoleMenu;
import com.zk.myapp.iam.domain.model.RoleMenuId;
import com.zk.myapp.iam.domain.model.User;
import com.zk.myapp.iam.infrastructure.persistence.JpaMenuRepository;
import com.zk.myapp.iam.infrastructure.persistence.JpaRoleMenuRepository;
import com.zk.myapp.iam.infrastructure.persistence.JpaRoleRepository;
import com.zk.myapp.iam.infrastructure.persistence.JpaUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class DataInitializer implements CommandLineRunner {
    private record MenuSeed(String id, String parentId, String title, String routePath, String icon, String permissionCode, int sortOrder) {
    }

    private static final List<MenuSeed> MENU_SEEDS = List.of(
            new MenuSeed("0", null, "系统首页", "/dashboard", "Odometer", "0", 0),
            new MenuSeed("1", null, "系统管理", "1", "HomeFilled", "1", 1),
            new MenuSeed("11", "1", "用户管理", "/system-user", null, "11", 2),
            new MenuSeed("12", "1", "角色管理", "/system-role", null, "12", 3),
            new MenuSeed("13", "1", "菜单管理", "/system-menu", null, "13", 4),
            new MenuSeed("2", null, "组件", "2", "Calendar", "2", 5),
            new MenuSeed("21", "2", "表单", "/form", null, "21", 6),
            new MenuSeed("22", "2", "上传", "/upload", null, "22", 7),
            new MenuSeed("23", "2", "走马灯", "/carousel", null, "23", 8),
            new MenuSeed("24", "2", "日历", "/calendar", null, "24", 9),
            new MenuSeed("25", "2", "水印", "/watermark", null, "25", 10),
            new MenuSeed("26", "2", "分步引导", "/tour", null, "26", 11),
            new MenuSeed("27", "2", "步骤条", "/steps", null, "27", 12),
            new MenuSeed("28", "2", "统计", "/statistic", null, "28", 13),
            new MenuSeed("29", "2", "三级菜单", "29", null, "29", 14),
            new MenuSeed("291", "29", "富文本编辑器", "/editor", null, "291", 15),
            new MenuSeed("292", "29", "markdown编辑器", "/markdown", null, "292", 16),
            new MenuSeed("3", null, "表格", "3", "Calendar", "3", 17),
            new MenuSeed("31", "3", "基础表格", "/table", null, "31", 18),
            new MenuSeed("32", "3", "可编辑表格", "/table-editor", null, "32", 19),
            new MenuSeed("33", "3", "导入Excel", "/import", null, "33", 20),
            new MenuSeed("34", "3", "导出Excel", "/export", null, "34", 21),
            new MenuSeed("4", null, "图表", "4", "PieChart", "4", 22),
            new MenuSeed("41", "4", "schart图表", "/schart", null, "41", 23),
            new MenuSeed("42", "4", "echarts图表", "/echarts", null, "42", 24),
            new MenuSeed("5", null, "图标", "/icon", "Guide", "5", 25),
            new MenuSeed("6", null, "附加页面", "6", "DocumentAdd", "6", 26),
            new MenuSeed("61", "6", "个人中心", "/ucenter", null, "61", 27),
            new MenuSeed("62", "6", "登录", "/login", null, "62", 28),
            new MenuSeed("63", "6", "注册", "/register", null, "63", 29),
            new MenuSeed("64", "6", "重设密码", "/reset-pwd", null, "64", 30),
            new MenuSeed("65", "6", "403", "/403", null, "65", 31),
            new MenuSeed("66", "6", "404", "/404", null, "66", 32),
            new MenuSeed("7", null, "主题", "/theme", "Brush", "7", 33)
    );

    private final JpaRoleRepository roleRepository;
    private final JpaUserRepository userRepository;
    private final JpaMenuRepository menuRepository;
    private final JpaRoleMenuRepository roleMenuRepository;
    private final JpaTableItemRepository tableItemRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(
            JpaRoleRepository roleRepository,
            JpaUserRepository userRepository,
            JpaMenuRepository menuRepository,
            JpaRoleMenuRepository roleMenuRepository,
            JpaTableItemRepository tableItemRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.menuRepository = menuRepository;
        this.roleMenuRepository = roleMenuRepository;
        this.tableItemRepository = tableItemRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        Role adminRole = roleRepository.findByRoleKey("admin")
                .orElseGet(() -> roleRepository.save(new Role("管理员", "admin", true)));
        Role userRole = roleRepository.findByRoleKey("user")
                .orElseGet(() -> roleRepository.save(new Role("普通用户", "user", true)));

        if (userRepository.findByUsername("admin").isEmpty()) {
            userRepository.save(User.register("admin", passwordEncoder.encode("123456"), "admin@myapp.com", "13800000000", adminRole));
        }
        if (userRepository.findByUsername("user").isEmpty()) {
            userRepository.save(User.register("user", passwordEncoder.encode("123456"), "user@myapp.com", "13900000000", userRole));
        }

        MENU_SEEDS.forEach(seed -> seedMenu(seed.id(), seed.parentId(), seed.title(), seed.routePath(), seed.icon(), seed.permissionCode(), seed.sortOrder()));

        ensureRoleMenus(adminRole.getId(), MENU_SEEDS.stream().map(MenuSeed::id).toList());
        ensureRoleMenus(userRole.getId(), List.of("0"));

        if (tableItemRepository.count() == 0) {
            tableItemRepository.saveAll(List.of(
                    new TableItem("张三", "https://lin-xin.gitee.io/images/post/wms.png", BigDecimal.valueOf(123), true, LocalDate.of(2019, 11, 1), "广东省东莞市长安镇"),
                    new TableItem("李四", "https://lin-xin.gitee.io/images/post/node3.png", BigDecimal.valueOf(456), true, LocalDate.of(2019, 10, 11), "广东省广州市白云区")
            ));
        }
    }

    private void ensureRoleMenus(Long roleId, List<String> menuIds) {
        Set<String> existingMenuIds = roleMenuRepository.findByIdRoleId(roleId)
                .stream()
                .map(roleMenu -> roleMenu.getId().getMenuId())
                .collect(Collectors.toSet());
        List<RoleMenu> missing = new ArrayList<>();
        for (String menuId : menuIds) {
            if (!existingMenuIds.contains(menuId)) {
                missing.add(new RoleMenu(new RoleMenuId(roleId, menuId)));
            }
        }
        if (!missing.isEmpty()) {
            roleMenuRepository.saveAll(missing);
        }
    }

    private void seedMenu(String id, String parentId, String title, String routePath, String icon, String permissionCode, int sortOrder) {
        if (menuRepository.findById(id).isEmpty()) {
            menuRepository.save(new Menu(id, parentId, title, routePath, icon, permissionCode, sortOrder, true));
        }
    }
}
