package com.prakash.rest_reference.service;

import com.prakash.rest_reference.dto.UserDtos.CreateUserRequest;
import com.prakash.rest_reference.dto.UserDtos.UpdateUserRequest;
import com.prakash.rest_reference.entity.User;
import com.prakash.rest_reference.exception.DuplicateResourceException;
import com.prakash.rest_reference.exception.ResourceNotFoundException;
import com.prakash.rest_reference.repository.UserRepository;
import com.prakash.rest_reference.spec.UserSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public Page<User> list(User.Status status, String email, Pageable pageable) {
        Specification<User> spec = Specification
                .where(UserSpecifications.hasStatus(status))
                .and(UserSpecifications.emailContains(email));
        return repository.findAll(spec, pageable);
    }

    @Transactional(readOnly = true)
    public User getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id));
    }

    public User create(CreateUserRequest req) {
        if (repository.existsByEmail(req.email())) {
            throw new DuplicateResourceException("A user with email " + req.email() + " already exists");
        }
        User user = new User(
                req.name(),
                req.email(),
                req.status() == null ? User.Status.ACTIVE : req.status()
        );
        return repository.save(user);
    }

    public User update(Long id, UpdateUserRequest req) {
        User user = getById(id);
        if (!user.getEmail().equals(req.email()) && repository.existsByEmail(req.email())) {
            throw new DuplicateResourceException("A user with email " + req.email() + " already exists");
        }
        user.setName(req.name());
        user.setEmail(req.email());
        user.setStatus(req.status());
        return repository.save(user);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("User", id);
        }
        repository.deleteById(id);
    }
}