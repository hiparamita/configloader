package com.example.config;

import com.example.exception.ConfigLoadException;
import com.example.model.ConfigProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ConfigLoader {
    private final ObjectMapper objectMapper;

    public ConfigLoader(){
        this.objectMapper = new ObjectMapper()
                .enable(SerializationFeature.INDENT_OUTPUT);
    }

    public ConfigProperties load(String resourceName ) {
       InputStream in = getClass().getClassLoader().getResourceAsStream(resourceName); ;
        if(in == null){
            throw new ConfigLoadException("Config file not found: " + resourceName);
        }
        try {
            return objectMapper.readValue(in, ConfigProperties.class);
        } catch (IOException e) {
            throw new ConfigLoadException("Failed to parse config file: " + resourceName, e);
        }
    }

    public static void main(String [] args){
        ConfigLoader loader = new ConfigLoader();
        ConfigProperties config = loader.load("config.json");
        System.out.println("App Name: " + config.appName());
        System.out.println("Database Host: " + config.database().host());
        System.out.println("Database Port: " + config.database().port());
        System.out.println("Feature Flags: " + config.featureFlags());
    }

}
