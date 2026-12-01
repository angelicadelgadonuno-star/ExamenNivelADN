package Brewery;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BeerTest {
    private static final LocalDate DATE = LocalDate.of(2024, 3, 10);

    private Lager lager;
    private IPA ipa;
    private Stout stout;

    @BeforeEach
    void setUp() {
        lager = new Lager("Pilsen Gold", 4.8, DATE, TypeOfBottle.GLASS_BOTTLE, 9.5);
        ipa   = new IPA("Hop Burst", 6.5, DATE, TypeOfBottle.GLASS_BOTTLE, 120.0);
        stout = new Stout("Midnight Velvet", 7.2, DATE, TypeOfBottle.KEG, "Roasted Barley");
    }

    @Test
    void validContainersAreAccepted() {
        assertDoesNotThrow(() -> new Lager("Summer Draft", 5.2, DATE, TypeOfBottle.CAN, 10.0));
        assertDoesNotThrow(() -> new IPA("Citrus Punch", 5.8, DATE, TypeOfBottle.CAN, 90.0));
    }

    @Test
    void lagerWithKegIsRejected(){
        assertThrows(IllegalArgumentException.class,
                () -> new Lager("Bad Lager", 5.0, DATE, TypeOfBottle.KEG, 9.0));
    }
    @Test
    void ipaWithKegIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new IPA("Bad IPA", 6.0, DATE, TypeOfBottle.KEG, 100.0));
    }
    @Test
    void stoutWithBottleIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Stout("Bad Stout", 7.0, DATE, TypeOfBottle.GLASS_BOTTLE, "Chocolate"));
    }

    @Test
    void onlyLagerAndIpaAreBottleable() {
        assertTrue(lager instanceof Bottleable);
        assertTrue(ipa instanceof Bottleable);
        assertFalse(stout instanceof Bottleable);
    }
}


