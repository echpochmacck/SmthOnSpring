package com.smetanin.nms.dto;

import com.smetanin.nms.entity.User;

/**
 * DTO for {@link User}
 */
public record UserDto(int id, String login, String email, String first_name, String last_name,
                      String roleName, boolean enabled) {
}