package com.biblioteca.livros.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException (String message) {
        super (message);
    }
}

