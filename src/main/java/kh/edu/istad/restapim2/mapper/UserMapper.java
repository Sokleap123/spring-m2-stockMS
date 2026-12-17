package kh.edu.istad.restapim2.mapper;

import kh.edu.istad.restapim2.dto.UserCreateRequest;
import kh.edu.istad.restapim2.dto.UserResponse;
import kh.edu.istad.restapim2.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse mapUserToUserResponse(User user);

    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

}
