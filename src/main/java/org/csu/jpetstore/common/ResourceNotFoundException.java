package org.csu.jpetstore.common;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resourceName, Object id) {
        super(resourceName + " not found with identifier: " + id);
    }
}
