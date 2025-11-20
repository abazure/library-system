package com.abazure.library.controller;

import com.abazure.library.dto.CreateUserRequest;
import com.abazure.library.dto.UpdateUserRequest;
import com.abazure.library.dto.UserResponse;
import com.abazure.library.dto.WebResponse;
import com.abazure.library.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<WebResponse<UserResponse>> create(@Valid @RequestBody CreateUserRequest request) {

        UserResponse userResponse = userService.create(request);
        var response = new WebResponse<>(
                "SUCCESS",
                userResponse
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WebResponse<UserResponse>> getById(@PathVariable Long id) {

        var userOpt = userService.findById(id);
        var response = new WebResponse<>(
                "SUCCESS",
                userOpt
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<WebResponse<List<UserResponse>>> getAll() {
        var users = userService.findAll();
        var response = new WebResponse<>(
                "SUCCESS",
                users
        );
        return ResponseEntity.ok(response);
    }
    @PutMapping("/{id}")
    public ResponseEntity<WebResponse<UserResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest request
    ) {
        UserResponse updatedUser = userService.update(id, request);
        var response = new WebResponse<>(
                "SUCCESS",
                updatedUser
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<WebResponse<UserResponse>> delete(@PathVariable Long id) {
        int deletedCount = userService.delete(id);
        var response = new WebResponse<UserResponse>(
                "SUCCESS",
                null
        );
        return ResponseEntity.ok(response);
    }
}
