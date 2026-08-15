package com.zk.myapp.catalog.application;

import com.zk.myapp.catalog.domain.model.TableItem;
import com.zk.myapp.catalog.domain.repository.TableItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TableItemApplicationService {
    private static final Logger log = LoggerFactory.getLogger(TableItemApplicationService.class);
    private final TableItemRepository tableItemRepository;

    public TableItemApplicationService(TableItemRepository tableItemRepository) {
        this.tableItemRepository = tableItemRepository;
    }

    public List<TableItem> list() {
        return tableItemRepository.findAll();
    }
}
