package com.zk.myapp.iam.domain.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "role_menus")
public class RoleMenu {
    @EmbeddedId
    private RoleMenuId id;

    protected RoleMenu() {
    }

    public RoleMenu(RoleMenuId id) {
        this.id = id;
    }

    public RoleMenuId getId() {
        return id;
    }
}
