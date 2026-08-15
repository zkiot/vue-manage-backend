package com.zk.myapp.iam.application;

import com.zk.myapp.iam.domain.model.Menu;
import com.zk.myapp.iam.domain.repository.MenuRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuApplicationService {
    private final MenuRepository menuRepository;

    public MenuApplicationService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public List<Menu> list() {
        return menuRepository.findAllOrderBySort();
    }

    public Menu create(String id, String parentId, String title, String routePath, String icon, String permissionCode, int sortOrder, boolean status) {
        if (menuRepository.findById(id).isPresent()) {
            throw new IllegalArgumentException("菜单ID已存在");
        }
        return menuRepository.save(new Menu(id, parentId, title, routePath, icon, permissionCode, sortOrder, status));
    }

    public Menu update(String id, String parentId, String title, String routePath, String icon, String permissionCode, int sortOrder, boolean status) {
        Menu menu = menuRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("菜单不存在"));
        menu.update(parentId, title, routePath, icon, permissionCode, sortOrder, status);
        return menuRepository.save(menu);
    }

    public void delete(String id) {
        menuRepository.deleteById(id);
    }
}
