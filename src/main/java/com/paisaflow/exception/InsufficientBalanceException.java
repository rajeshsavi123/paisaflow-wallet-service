package com.paisaflow.exception;

public class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException(Long id) { super("Account " + id + " has insufficient funds"); }
}
