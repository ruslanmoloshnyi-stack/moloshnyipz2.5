package com.ua.autoparts.service;
public class PartNotFoundException extends RuntimeException {
    public PartNotFoundException(Long id) { super("Part not found: " + id); }
}
