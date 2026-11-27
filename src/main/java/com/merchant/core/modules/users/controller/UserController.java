package com.merchant.core.modules.users.controller;

import com.merchant.core.modules.users.dto.*;
import com.merchant.core.modules.users.entity.UserEntity;
import com.merchant.core.modules.users.service.UserService;
import com.merchant.core.shared.response.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody CreateUserDTO createUserDTO) {

        UserResponseDTO user = userService.createUser(createUserDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<UserEntity> findUserByUsername(@PathVariable String username) {

        UserEntity user = this.userService.findUserByUsername(username);

        return ResponseEntity.ok(user);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UserResponseDTO> findAllUsers(@PathVariable String email) {

        UserResponseDTO user = this.userService.findUserByEmail(email);

        return ResponseEntity.ok(user);
    }

    @GetMapping
    public ResponseEntity<PageResponse<UserResponseDTO>> findAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {

        PageResponse<UserResponseDTO> users = userService.findAllUsers(page, size);

        return ResponseEntity.ok(users);
    }

    @GetMapping("{id}")
    public ResponseEntity<UserResponseDTO> findUserById(@PathVariable UUID id) {

        UserResponseDTO user = userService.findUserById(id);

        return ResponseEntity.ok(user);
    }

    @PutMapping("{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable UUID id, @Valid @RequestBody UpdateUserDTO updateUserDTO) {

        UserResponseDTO userUpdate = this.userService.updateUser(id, updateUserDTO);

        return ResponseEntity.ok(userUpdate);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Boolean> deleteUserById(@PathVariable UUID id) {

        this.userService.deleteUser(id);

        return ResponseEntity.ok(true);
    }
}