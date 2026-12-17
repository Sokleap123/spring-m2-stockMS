package kh.edu.istad.restapim2.dto;

public record UserUpdateRequest(
        String name,
        Boolean isActive
) {
}
