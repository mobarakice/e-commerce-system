package com.ecommerce.user.domain;

import com.ecommerce.shared.domain.AggregateRoot;
import com.ecommerce.shared.types.UserId;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "users", schema = "user_module")
public class User extends AggregateRoot<UserId> {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatus status = UserStatus.PENDING_VERIFICATION;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_roles", schema = "user_module", joinColumns = @JoinColumn(name = "user_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private Set<UserRole> roles = new HashSet<>();

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    protected User() {
    } // JPA

    private User(UUID id, String email, String passwordHash, String firstName, String lastName, String phoneNumber) {
        this.id = id;
        this.email = email.toLowerCase().trim();
        this.passwordHash = passwordHash;
        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
        this.phoneNumber = phoneNumber;
        this.roles.add(UserRole.CUSTOMER);
    }

    public static User create(String email, String passwordHash, String firstName, String lastName,
            String phoneNumber) {
        var user = new User(UUID.randomUUID(), email, passwordHash, firstName, lastName, phoneNumber);
        user.registerEvent(new UserCreatedEvent(user.getUserId(), email));
        return user;
    }

    @Override
    public UserId getId() {
        return new UserId(id);
    }

    public UserId getUserId() {
        return new UserId(id);
    }

    public void verify() {
        if (status != UserStatus.PENDING_VERIFICATION) {
            throw new IllegalStateException("User is not pending verification");
        }
        status = UserStatus.ACTIVE;
        updatedAt = Instant.now();
        registerEvent(new UserVerifiedEvent(getUserId()));
    }

    public void suspend(String reason) {
        status = UserStatus.SUSPENDED;
        updatedAt = Instant.now();
        registerEvent(new UserSuspendedEvent(getUserId(), reason));
    }

    public void updateProfile(String firstName, String lastName, String phoneNumber) {
        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
        this.phoneNumber = phoneNumber;
        this.updatedAt = Instant.now();
    }

    public void addRole(UserRole role) {
        roles.add(role);
        updatedAt = Instant.now();
    }

    public void removeRole(UserRole role) {
        if (role == UserRole.CUSTOMER) {
            throw new IllegalArgumentException("Cannot remove CUSTOMER role");
        }
        roles.remove(role);
        updatedAt = Instant.now();
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    // Getters
    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public UserStatus getStatus() {
        return status;
    }

    public Set<UserRole> getRoles() {
        return Set.copyOf(roles);
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
