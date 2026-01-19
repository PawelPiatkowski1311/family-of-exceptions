package com.example.lab_5.Exceptions;

public class CharacterLimitExceededException extends OperationException {
    public CharacterLimitExceededException(String message) {
        super(message);
    }
}
