package com.zk.myapp.iam.domain.repository;

import com.zk.myapp.iam.domain.model.Menu;

import java.util.List;
import java.util.Optional;

public interface MenuRepository {
    List<Menu> findAllOrderBySort();

    Optional<Menu> findById(String id);

    Menu save(Menu menu);

    void deleteById(String id);
}
