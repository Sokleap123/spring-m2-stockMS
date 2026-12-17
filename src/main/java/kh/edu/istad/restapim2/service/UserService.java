package kh.edu.istad.restapim2.service;

import kh.edu.istad.restapim2.dto.UserCreateRequest;
import kh.edu.istad.restapim2.dto.UserResponse;
import kh.edu.istad.restapim2.dto.UserUpdateRequest;
import kh.edu.istad.restapim2.model.User;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {


    /**
     * Delete an existing user by ID
     */
    void deleteById(UUID id);


    /**
     * Update an existing user by ID
     */
    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);


    /**
     * Create a new user
     */
    UserResponse create(UserCreateRequest userCreateRequest);


    /**
     * Get all users with pagination
     * @param pageNumber is the page number to retrieve
     * @param pageSize is the number of users to retrieve per page
     * @return Page of UserResponse
     */
    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);

    // YOUR LOGIC
    List<UserResponse> getAll();

    UserResponse getById(UUID id);

}