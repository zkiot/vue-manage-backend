package com.zk.myapp.iam.infrastructure.persistence;

import com.zk.myapp.iam.domain.model.Menu;
import com.zk.myapp.iam.domain.repository.MenuRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MenuRepositoryImpl implements MenuRepository {
    private final JpaMenuRepository jpaMenuRepository;

    public MenuRepositoryImpl(JpaMenuRepository jpaMenuRepository) {
        this.jpaMenuRepository = jpaMenuRepository;
    }

    @Override
    public List<Menu> findAllOrderBySort() {
        return jpaMenuRepository.findAllByOrderBySortOrderAscIdAsc();
    }

    @Override
    public Optional<Menu> findById(String id) {
        return jpaMenuRepository.findById(id);
    }

    @Override
    public Menu save(Menu menu) {
        return jpaMenuRepository.save(menu);
    }

    @Override
    public void deleteById(String id) {
        jpaMenuRepository.deleteById(id);
    }
}
