package com.pluralsight.sneakerdrops.data;

import com.pluralsight.sneakerdrops.models.Brand;
import com.pluralsight.sneakerdrops.models.Sneaker;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
public class SneakerRepositoryTest {

    @Autowired
    private SneakerRepository sneakerRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void findById_AfterSave_ReturnsTheStoredSneaker() {
        // Arrange
        Brand jordan = entityManager.persistAndFlush(new Brand("Jordan"));
        Sneaker saved = entityManager.persistAndFlush(new Sneaker("Jordan Rise", 200.00, 2025, jordan));

        // Act
        Sneaker found = sneakerRepository.findById(saved.getId()).orElseThrow();

        // Assert
        assertEquals("Jordan Rise", found.getModel());
        assertEquals(2025, found.getReleaseYear());
        assertEquals(200.00, found.getPrice(), 0.001);
    }

    @Test
    void findById_SavedSneakerWithBrand_KeepsTheRelationship() {
        // Arrange
        Brand redBook = entityManager.persistAndFlush(new Brand("RedBook"));
        Sneaker saved = entityManager.persistAndFlush(new Sneaker("New Rise", 100.00, 2020, redBook));

        // Act
        Sneaker found = sneakerRepository.findById(saved.getId()).orElseThrow();

        // Assert
        assertEquals("RedBook", found.getBrand().getName());
    }
}
