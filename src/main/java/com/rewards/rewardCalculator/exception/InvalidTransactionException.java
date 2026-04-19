package com.rewards.rewardCalculator.exception;
/**
 * Custom exception for invalid transactions.
 */
public class InvalidTransactionException extends RuntimeException {
    public InvalidTransactionException(String message) {
        super(message);
    }
}
