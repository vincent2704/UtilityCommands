package org.shari.deathlocator.storage;


public record DeathLocationData(int x, int y, int z, String dimension, long timestamp) {}