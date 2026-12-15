package com.smetanin.nms.dto;

import com.smetanin.nms.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO for {@link com.smetanin.nms.entity.User}
 */
public record UserCreateDto(String login, @Size(min = 4) @NotBlank String password, @Email @NotBlank String email,
                            @NotBlank String first_name, @NotBlank String last_name, @NotNull UserCreateDto.RoleDto1 role) {
    /**
     * DTO for {@link Role}
     */
    public record RoleDto1(int id) {
    }
}