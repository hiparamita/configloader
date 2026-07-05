package com.example.model;

public record DatabaseSettings(String host, int port, String username, String password, String name) {
}
