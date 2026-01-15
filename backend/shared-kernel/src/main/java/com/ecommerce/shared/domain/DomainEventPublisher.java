package com.ecommerce.shared.domain;

import java.util.List;

/**
 * Interface for domain event publishers.
 */
public interface DomainEventPublisher {
    void publish(DomainEvent event);

    void publishAll(List<DomainEvent> events);
}
