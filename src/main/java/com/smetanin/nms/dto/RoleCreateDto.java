package com.smetanin.nms.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Objects;

/**
 * DTO for {@link com.smetanin.nms.entity.Role}
 */
public class RoleCreateDto {
    @NotNull
    @NotEmpty
    private final String name;

    public RoleCreateDto(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}