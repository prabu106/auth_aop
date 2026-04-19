package com.test.aop.entity;

import java.util.Set;

public enum Role {
    ROLE_ADMIN(Set.of(Permission.READ, Permission.WRITE, Permission.DELETE)),
    ROLE_DEV(Set.of(Permission.READ));

    private final Set<Permission> permissions;

    Role(Set<Permission> permissions) {
        this.permissions = permissions;
    }
    public Set<Permission> getPermissions() {
        return permissions;
    }
}
