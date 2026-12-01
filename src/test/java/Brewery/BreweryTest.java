package Brewery;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BreweryTest {

    private Brewery brewery;

    @BeforeEach
    void setUp() {
        brewery = new Brewery();

        brewery.addBeer(new Lager("Pilsen Gold", 4.8, LocalDate.of(2024, 3, 10), TypeOfBottle.GLASS_BOTTLE, 9.5));
        brewery.addBeer(new IPA("Hop Burst", 6.5, LocalDate.of(2024, 2, 15), TypeOfBottle.GLASS_BOTTLE, 120.0));
        brewery.addBeer(new Stout("Midnight Velvet", 7.2, LocalDate.of(2024, 1, 20), TypeOfBottle.KEG, "Roasted Barley"));
    }

    @Test
    void getAllBeersReturnAllBeers() {
        assertEquals(3, brewery.getAllBeers().size());
    }

    @Test
    void getAllBeersAboveAlcoholVolumeFiltersCorrectly() {
        assertEquals(2, brewery.getBeersAboveAlcoholVolume(5.0).size());
    }

}