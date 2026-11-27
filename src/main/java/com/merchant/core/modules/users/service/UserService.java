package com.merchant.core.modules.users.service;

import com.merchant.core.modules.auth.dto.LoginResponseDTO;
import com.merchant.core.modules.auth.dto.LoginUserDTO;
import com.merchant.core.modules.auth.dto.RegisterUserDTO;
import com.merchant.core.modules.users.dto.*;
import com.merchant.core.modules.users.entity.UserEntity;
import com.merchant.core.modules.users.enums.UserRole;
import org.springframework.core.io.Resource;
import com.merchant.core.shared.response.PageResponse;

import java.util.List;
import java.util.UUID;

public interface UserService {

    void registerUser(RegisterUserDTO registerUserDTO );
    LoginResponseDTO loginUser(LoginUserDTO loginUserDTO);
    UserResponseDTO createUser(CreateUserDTO createUserDTO);
    UserResponseDTO updateUser(UUID id, UpdateUserDTO updateUserDTO);
    PageResponse<UserResponseDTO> findAllUsers(int page, int size);
    UserResponseDTO findUserById(UUID id);
    UserEntity findUserByUsername(String username);
    UserResponseDTO findUserByEmail(String email);
    void deleteUser(UUID id);
    UserEntity findUserEntityById(UUID id);
    UserEntity findUserEntityByEmail(String email);

}
