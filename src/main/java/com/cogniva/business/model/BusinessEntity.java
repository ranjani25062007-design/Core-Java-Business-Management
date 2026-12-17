package com.cogniva.business.model;

import java.util.Objects;

public abstract class BusinessEntity {
    private final String id;
    protected BusinessEntity(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id cannot be blank");
        this.id = id;
    }
    public String getId() { return id; }
    @Override public final boolean equals(Object other) {
        return this == other || (other != null && getClass() == other.getClass()
                && id.equals(((BusinessEntity) other).id));
    }
    @Override public final int hashCode() { return Objects.hash(getClass(), id); }
}
