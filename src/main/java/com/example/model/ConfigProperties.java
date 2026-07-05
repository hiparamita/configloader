package com.example.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

public record ConfigProperties(String appName, DatabaseSettings database, Map<String, Boolean> featureFlags) {
    @JsonCreator
    public ConfigProperties(@JsonProperty("appName") String appName, @JsonProperty("database") DatabaseSettings database, @JsonProperty("featureFlags") Map<String, Boolean> featureFlags) {
        this.appName = appName;
        this.database = database;
        // Defensive copy + null-safety so callers never see a null or mutable map
        this.featureFlags = featureFlags == null ? Map.of() : Map.copyOf(featureFlags);
    }
}

