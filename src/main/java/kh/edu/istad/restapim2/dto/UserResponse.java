package kh.edu.istad.restapim2.dto;


import java.util.UUID;

public record UserResponse(
        UUID id,
        String name,
        String isActive
) {
}