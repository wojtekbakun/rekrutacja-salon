package com.example.dealership.document;

import java.util.Set;

public enum DocumentStatus {
    PENDING,
    VERIFIED,
    REJECTED;

    /**
     * The only place that decides allowed status changes (INTENT A7).
     * REJECTED -> VERIFIED is allowed by the director's decision (INTENT K1); the service additionally
     * returns 409 when the vehicle already has another active document of that type (INTENT A6).
     * VERIFIED -> REJECTED is allowed so an error found after verification does not block the vehicle (Z3).
     */
    public boolean canTransitionTo(DocumentStatus target) {
        return switch (this) {
            case PENDING -> Set.of(VERIFIED, REJECTED).contains(target);
            case VERIFIED -> target == REJECTED;
            case REJECTED -> target == VERIFIED;
        };
    }

    public boolean isActive() {
        return this != REJECTED;
    }
}
