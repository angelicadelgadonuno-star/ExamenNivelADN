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

    @Override
    public boolean isContainerAllowed(TypeOfBottle type) {
        return type.canBeBottled();
    }

    @Override
    public String beerBrewingProcess() {
        return "bottom fermentation at " + fermentationTemperature
                + " °C, matured for 4 weeks";
    }

    @Override
    public String getBeerRelevantInfo() {
        return "The " + getBeerName() + " (ABV " + getAlcoholVolume() + "%, brewed on " + getManufactureDate() + ") is a Lager brewed with "
                + beerBrewingProcess() + " and " + bottlingProcess();
    }
}
