package com.cogniva.business.repository;

import com.cogniva.business.model.BusinessEntity;
import java.util.List;
import java.util.Optional;

public interface BusinessRepository<T extends BusinessEntity> {
    void save(T entity);
    Optional<T> findById(String id);
    List<T> findAll();
    boolean deleteById(String id);
}
