package com.zk.myapp.catalog.infrastructure.persistence;

import com.zk.myapp.catalog.domain.model.TableItem;
import com.zk.myapp.catalog.domain.repository.TableItemRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TableItemRepositoryImpl implements TableItemRepository {
    private final JpaTableItemRepository jpaTableItemRepository;

    public TableItemRepositoryImpl(JpaTableItemRepository jpaTableItemRepository) {
        this.jpaTableItemRepository = jpaTableItemRepository;
    }

    @Override
    public List<TableItem> findAll() {
        return jpaTableItemRepository.findAll();
    }
}
