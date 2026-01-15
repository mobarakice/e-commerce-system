package com.ecommerce.user.application;

import com.ecommerce.shared.domain.DomainEventPublisher;
import com.ecommerce.shared.types.UserId;
import com.ecommerce.user.domain.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final DomainEventPublisher eventPublisher;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder,
            DomainEventPublisher eventPublisher) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.eventPublisher = eventPublisher;
    }

    public UserId createUser(CreateUserCommand command) {
        if (userRepository.existsByEmail(command.email())) {
            throw new IllegalArgumentException("Email already registered: " + command.email());
        }

        var user = User.create(
                command.email(),
                passwordEncoder.encode(command.password()),
                command.firstName(),
                command.lastName(),
                command.phoneNumber());

        userRepository.save(user);
        eventPublisher.publishAll(user.clearEvents());

        return user.getUserId();
    }

    public void verifyUser(UserId userId) {
        var user = userRepository.findById(userId.value())
                .orElseThrow(() -> new UserNotFoundException(userId));

        user.verify();
        userRepository.save(user);
        eventPublisher.publishAll(user.clearEvents());
    }

    public void updateProfile(UserId userId, UpdateProfileCommand command) {
        var user = userRepository.findById(userId.value())
                .orElseThrow(() -> new UserNotFoundException(userId));

        user.updateProfile(command.firstName(), command.lastName(), command.phoneNumber());
        userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public UserDto getUser(UserId userId) {
        var user = userRepository.findById(userId.value())
                .orElseThrow(() -> new UserNotFoundException(userId));
        return toDto(user);
    }

    @Transactional(readOnly = true)
    public UserDto getUserByEmail(String email) {
        return userRepository.findByEmail(email.toLowerCase().trim())
                .map(this::toDto)
                .orElse(null);
    }

    private UserDto toDto(User user) {
        return new UserDto(
                user.getUserId().toString(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getFullName(),
                user.getPhoneNumber(),
                user.getStatus().name(),
                user.getRoles().stream().map(Enum::name).toList());
    }

    // Commands
    public record CreateUserCommand(
            String email, String password, String firstName, String lastName, String phoneNumber) {
    }

    public record UpdateProfileCommand(String firstName, String lastName, String phoneNumber) {
    }

    // DTOs
    public record UserDto(
            String id, String email, String firstName, String lastName,
            String fullName, String phoneNumber, String status, java.util.List<String> roles) {
    }

    // Exceptions
    public static class UserNotFoundException extends RuntimeException {
        public UserNotFoundException(UserId userId) {
            super("User not found: " + userId);
        }
    }
}
