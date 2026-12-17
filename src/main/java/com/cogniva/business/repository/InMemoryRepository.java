package com.cogniva.business.repository;

import com.cogniva.business.model.BusinessEntity;
import java.util.*;

public class InMemoryRepository<T extends BusinessEntity> implements BusinessRepository<T> {
    private final Map<String, T> entities = new LinkedHashMap<>();
    @Override public void save(T entity) { Objects.requireNonNull(entity, "entity"); entities.put(entity.getId(), entity); }
    @Override public Optional<T> findById(String id) { return Optional.ofNullable(entities.get(id)); }
    @Override public List<T> findAll() { return List.copyOf(entities.values()); }
    @Override public boolean deleteById(String id) { return entities.remove(id) != null; }
    public int count() { return entities.size(); }
}
