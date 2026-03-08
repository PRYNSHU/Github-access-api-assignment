package org.example.javaassign.model;

import lombok.Data;

@Data
public class RepositoryDTO {

    private String name;
    private String permission;

    public RepositoryDTO() {}

    public RepositoryDTO(String name, String permission) {
        this.name = name;
        this.permission = permission;
    }

    public String getName() {
        return name;
    }

    public String getPermission() {
        return permission;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPermission(String permission) {
        this.permission = permission;
    }
}