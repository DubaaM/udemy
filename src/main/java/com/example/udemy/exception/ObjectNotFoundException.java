package com.example.udemy.exception;

public class ObjectNotFoundException extends RuntimeException {

    private final String objectName;
    private final Object identifier;

    public ObjectNotFoundException(String objectName, Object identifier) {
        super(String.format("%s not found: %s", objectName, identifier));
        this.objectName = objectName;
        this.identifier = identifier;
    }

    public String getObjectName() {
        return objectName;
    }

    public Object getIdentifier() {
        return identifier;
    }
}
