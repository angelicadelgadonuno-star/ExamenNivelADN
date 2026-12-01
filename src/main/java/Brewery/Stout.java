package Brewery;

import java.time.LocalDate;

public class Stout extends Beer{

    private final String maltType;

    public Stout(String beerName, double alcoholVolume, LocalDate manufactureDate, TypeOfBottle typeOfBottle, String maltType) {
        super(beerName, alcoholVolume, manufactureDate, typeOfBottle);
        this.maltType = maltType;
    }

    public String getMaltType() {
        return maltType;
    }

    @Override
    public boolean isContainerAllowed(TypeOfBottle type) {
        return type == TypeOfBottle.KEG;
    }

    @Override
    public String beerBrewingProcess() {
        return maltType + " malt, top fermentation at high temperature, matured 6 weeks";
    }

    @Override
    public String getBeerRelevantInfo() {
        return "The " + getBeerName() + " (ABV " + getAlcoholVolume()+ "%, brewed on " + getManufactureDate() + ") is a Stout brewed with "
                + beerBrewingProcess() + " and sold only in a "
                + getTypeOfBottle().displayName() + " (not bottled).";
    }
}
