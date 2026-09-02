package com.orbitgard.service;

import com.orbitgard.entity.User;
import com.orbitgard.exceptions.ErrorCode;

import java.util.UUID;
import java.util.Optional;

public interface ChildSpendingLimitService {

    /**
     * Returns the limit that would be exceeded by this debit.  It does not
     * throw: callers record a BLOCKED transaction for a child attempt rather
     * than rolling the whole request back.
     */
    Optional<ErrorCode> exceededLimitIfChild(User sender, UUID senderWalletId, long amountCents);
}
