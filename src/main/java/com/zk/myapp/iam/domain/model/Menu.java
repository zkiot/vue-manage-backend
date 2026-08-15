package com.zk.myapp.iam.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "menus")
public class Menu {
    @Id
    @Column(length = 32)
    private String id;

    @Column(name = "parent_id", length = 32)
    private String parentId;

    @Column(nullable = false, length = 128)
    private String title;

    @Column(name = "route_path", nullable = false, length = 128)
    private String routePath;

    @Column(length = 64)
    private String icon;

    @Column(name = "permission_code", length = 64)
    private String permissionCode;

    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    @Column(nullable = false)
    private boolean status;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    protected Menu() {
    }

    public Menu(String id, String parentId, String title, String routePath, String icon, String permissionCode, int sortOrder, boolean status) {
        this.id = id;
        this.parentId = parentId;
        this.title = title;
        this.routePath = routePath;
        this.icon = icon;
        this.permissionCode = permissionCode;
        this.sortOrder = sortOrder;
        this.status = status;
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

    public void update(String parentId, String title, String routePath, String icon, String permissionCode, int sortOrder, boolean status) {
        this.parentId = parentId;
        this.title = title;
        this.routePath = routePath;
        this.icon = icon;
        this.permissionCode = permissionCode;
        this.sortOrder = sortOrder;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getParentId() {
        return parentId;
    }

    public String getTitle() {
        return title;
    }

    public String getRoutePath() {
        return routePath;
    }

    public String getIcon() {
        return icon;
    }

    public String getPermissionCode() {
        return permissionCode;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public boolean isStatus() {
        return status;
    }
}
