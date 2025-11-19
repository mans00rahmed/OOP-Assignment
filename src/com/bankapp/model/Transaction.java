package com.bankapp.model;

import java.time.LocalDateTime;

// Java 21 record (immutable data carrier)
public record Transaction(
        String accountNumber,
        TransactionType type,
        double amount,
        LocalDateTime timestamp
) {}
