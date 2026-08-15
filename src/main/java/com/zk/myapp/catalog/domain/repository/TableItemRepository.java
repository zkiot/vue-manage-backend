package com.zk.myapp.catalog.domain.repository;

import com.zk.myapp.catalog.domain.model.TableItem;

import java.util.List;

public interface TableItemRepository {
    List<TableItem> findAll();
}
