package com.yurii.pavlenko.catalog.models;

/**
 * A record representing a city in the catalog.
 * Java automatically generates equals(), hashCode(), and toString()
 * based on the name and population components.
 */
public record City(String name, int population) {
}