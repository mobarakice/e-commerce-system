package com.ecommerce.user.domain;

import com.ecommerce.shared.domain.DomainEvent;
import com.ecommerce.shared.types.UserId;

public final class UserCreatedEvent extends DomainEvent {
    private final String email;

    public UserCreatedEvent(UserId userId, String email) {
        super(userId.toString(), "User");
        this.email = email;
    }

    @Override
    public String getEventType() {
        return "UserCreated";
    }

    public String getEmail() {
        return email;
    }
}

public final class UserVerifiedEvent extends DomainEvent {
    public UserVerifiedEvent(UserId userId) {
        super(userId.toString(), "User");
    }

    @Override
    public String getEventType() {
        return "UserVerified";
    }
}

public final class UserSuspendedEvent extends DomainEvent {
    private final String reason;

    public UserSuspendedEvent(UserId userId, String reason) {
        super(userId.toString(), "User");
        this.reason = reason;
    }

    @Override
    public String getEventType() {
        return "UserSuspended";
    }

    public String getReason() {
        return reason;
    }
}
