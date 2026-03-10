package com.odegaa.oauth2.users;

public record UserDTO(
        String given_name,
        String fullName,
        String email
) {
}
