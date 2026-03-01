package com.jguzman.exception;

public class ResourceNotFoundException extends RuntimeException{

    private final String name;
    private final Long id;

    public ResourceNotFoundException(String resourceName, Long resourceId) {
        super(String.format("%s not found with id %d", resourceName, resourceId));
        this.name = resourceName;
        this.id = resourceId;
    }

    public String getResourceName() {return name;}

    public Long getResourceId() {return id;}
}
