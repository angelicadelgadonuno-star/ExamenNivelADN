package Brewery;

import java.time.LocalDate;

public class Lager extends Beer implements Bottleable {

    private final double fermentationTemperature;

    public Lager(String beerName, double alcoholVolume, LocalDate manufactureDate, TypeOfBottle typeOfBottle, double fermentationTemperature) {
        super(beerName, alcoholVolume, manufactureDate, typeOfBottle);
        this.fermentationTemperature = fermentationTemperature;
    }

    @Override
    public String bottlingProcess() {
        return "bottled in a " + getTypeOfBottle().displayName()
                + " under low-oxygen conditions.";
    }
}
