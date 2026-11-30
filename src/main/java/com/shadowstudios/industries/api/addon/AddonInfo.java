package com.shadowstudios.industries.api.addon;

import java.util.Objects;

public record AddonInfo(String id, String name, String version) {

    public AddonInfo {
        Objects.requireNonNull(id, "Addon ID cannot be null");
        Objects.requireNonNull(name, "Addon name cannot be null");
        Objects.requireNonNull(version, "Addon version cannot be null");

        if (id.isBlank() || name.isBlank() || version.isBlank()) {
            throw new IllegalArgumentException("Addon information cannot be blank");
        }
    }
}
