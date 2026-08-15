package com.zk.myapp.catalog.infrastructure.persistence;

import com.zk.myapp.catalog.domain.model.TableItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaTableItemRepository extends JpaRepository<TableItem, Long> {
}
