package com.zk.myapp.catalog.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "table_items")
public class TableItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 128)
    private String name;

    @Column(length = 512)
    private String thumb;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal money;

    @Column(nullable = false)
    private boolean state;

    @Column(name = "event_date")
    private LocalDate eventDate;

    @Column(length = 255)
    private String address;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    protected TableItem() {
    }

    public TableItem(String name, String thumb, BigDecimal money, boolean state, LocalDate eventDate, String address) {
        this.name = name;
        this.thumb = thumb;
        this.money = money;
        this.state = state;
        this.eventDate = eventDate;
        this.address = address;
    }

    @PrePersist
    void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getThumb() {
        return thumb;
    }

    public BigDecimal getMoney() {
        return money;
    }

    public boolean isState() {
        return state;
    }

    public LocalDate getEventDate() {
        return eventDate;
    }

    public String getAddress() {
        return address;
    }
}
