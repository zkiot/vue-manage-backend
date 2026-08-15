package com.zk.myapp.catalog.interfaces.rest;

import com.zk.myapp.catalog.application.TableItemApplicationService;
import com.zk.myapp.catalog.domain.model.TableItem;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/table-items")
public class TableItemController {
    private final TableItemApplicationService tableItemApplicationService;

    public TableItemController(TableItemApplicationService tableItemApplicationService) {
        this.tableItemApplicationService = tableItemApplicationService;
    }

    @GetMapping
    public Map<String, Object> list() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-M-d");
        List<TableItemListItem> list = tableItemApplicationService.list().stream()
                .map(item -> new TableItemListItem(
                        item.getId(),
                        item.getName(),
                        item.getThumb(),
                        item.getMoney(),
                        item.isState(),
                        item.getEventDate() == null ? null : item.getEventDate().format(dateFormatter),
                        item.getAddress()
                )).toList();
        return Map.of("list", list, "pageTotal", list.size());
    }

    public record TableItemListItem(
            Long id,
            String name,
            String thumb,
            java.math.BigDecimal money,
            boolean state,
            String date,
            String address
    ) {
    }
}
