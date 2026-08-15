package com.zk.myapp.iam.infrastructure.persistence;

import com.zk.myapp.iam.domain.model.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaMenuRepository extends JpaRepository<Menu, String> {
    List<Menu> findAllByOrderBySortOrderAscIdAsc();
}
