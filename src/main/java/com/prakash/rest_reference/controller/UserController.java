package com.prakash.rest_reference.controller;

import com.prakash.rest_reference.dto.PagedResponse;
import com.prakash.rest_reference.dto.UserDtos.CreateUserRequest;
import com.prakash.rest_reference.dto.UserDtos.UpdateUserRequest;
import com.prakash.rest_reference.dto.UserDtos.UserResponse;
import com.prakash.rest_reference.entity.User;
import com.prakash.rest_reference.mapper.UserMapper;
import com.prakash.rest_reference.service.UserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService service;
    private final UserMapper mapper;

    public UserController(UserService service, UserMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public ResponseEntity<PagedResponse<UserResponse>> list(
            @RequestParam(required = false) User.Status status,
            @RequestParam(required = false) String email,
            @PageableDefault(size = 10, sort = "createdAt") Pageable pageable) {

        Page<User> page = service.list(status, email, pageable);
        return ResponseEntity.ok(PagedResponse.from(page, mapper::toResponse));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toResponse(service.getById(id)));
    }

    @PostMapping
    public ResponseEntity<UserResponse> create(@Valid @RequestBody CreateUserRequest request) {
        User created = service.create(request);
        URI location = URI.create("/api/v1/users/" + created.getId());
        return ResponseEntity.created(location).body(mapper.toResponse(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(@PathVariable Long id,
                                               @Valid @RequestBody UpdateUserRequest request) {
        return ResponseEntity.ok(mapper.toResponse(service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}