package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.data.BrandRepository;
import com.pluralsight.sneakerdrops.data.SneakerRepository;
import com.pluralsight.sneakerdrops.data.SneakerRepositoryTest;
import com.pluralsight.sneakerdrops.models.Brand;
import com.pluralsight.sneakerdrops.models.Sneaker;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SneakerServiceTest {

    @Mock // Fake version
    private SneakerRepository sneakerRepository;

    @Mock // Fake version
    private BrandRepository brandRepository;

    @InjectMocks // Real Sneaker Service but calls the fakes repos instead of the real repos
    private SneakerService sneakerService;

    @Test
    void byId_MissingId_ReturnNull() {
        // Arrange
        when(sneakerRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Sneaker found = sneakerService.byId(99L);

        // Assert
        assertNull(found);
    }

    @Test
    void byId_ExistingId_ReturnsTheSneaker() {
        // Arrange
        Sneaker sneaker = new Sneaker("Jordan Rise", 200.40, 2024, new Brand("Jordan"));
        when(sneakerRepository.findById(1L)).thenReturn(Optional.of(sneaker));

        // Act
        Sneaker found = sneakerService.byId(1L);

        //Assert
        assertNotNull(found);
        assertEquals("Jordan Rise", found.getModel());
        assertEquals(2024, found.getReleaseYear());
    }

    @Test
    void createSneaker_NewSneaker_ResolvesSneakerAndSaves() {
        // Arrange
        Brand jordan = new Brand("Jordan");
        jordan.setId(2L);
        Sneaker incoming = new Sneaker("New Sneaker", 200.00, 2025, jordan);
        when(brandRepository.findById(2L)).thenReturn(Optional.of(jordan));
        when(sneakerRepository.save(any(Sneaker.class))).thenAnswer(inv -> inv.getArgument(0));

        //Act
        Sneaker saved = sneakerService.createSneaker(incoming);

        // Assert
        assertEquals("Jordan", saved.getBrand().getName());
        verify(sneakerRepository).save(incoming);
    }

    @Test
    void search_MinPriceFilter_ReturnsOnlyHigherRated() {
        // Arrange
        Brand jordan = new Brand("Jordan");
        Sneaker high = new Sneaker("Jordan Rise", 200.00, 2025, jordan);
        Sneaker low = new Sneaker("Old Jordan Rise", 100.00, 2020, jordan);
        when(sneakerRepository.findAll()).thenReturn(List.of(high, low));

        // Act
        List<Sneaker> found = sneakerService.search(null, null, 190.0, null, null, null);

        // Assert
        assertEquals(1, found.size());
        assertEquals("Jordan Rise", found.get(0).getModel());
    }
}