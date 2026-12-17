package com.cogniva.business.repository;

import com.cogniva.business.model.Customer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InMemoryRepositoryTest {
    @Test void savesFindsAndDeletesEntity() {
        var repository = new InMemoryRepository<Customer>();
        var customer = new Customer("C1", "Asha", "asha@example.com");
        repository.save(customer);
        assertTrue(repository.findById("C1").isPresent());
        assertEquals(1, repository.findAll().size());
        assertTrue(repository.deleteById("C1"));
        assertTrue(repository.findById("C1").isEmpty());
    }
}
