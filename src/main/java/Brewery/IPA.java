package Brewery;

import java.time.LocalDate;

public class IPA extends Beer implements Bottleable {

    private final double gramsOfHop;

    public IPA(String beerName, double alcoholVolume, LocalDate manufactureDate, TypeOfBottle typeOfBottle, double gramsOfHop) {
        super(beerName, alcoholVolume, manufactureDate, typeOfBottle);
        this.gramsOfHop = gramsOfHop;
    }

    @Override
    public boolean isContainerAllowed(TypeOfBottle type) {
        return type.canBeBottled();
    }

    @Override
    public String beerBrewingProcess() {
        return "top fermentation and " + gramsOfHop
                + " grams of hops, dry-hopped for intense aroma, matured 3 weeks";
    }

    @Override
    public String getBeerRelevantInfo() {
        return "The " + getBeerName() + " (ABV " + getAlcoholVolume() + "%, brewed on " + getManufactureDate() + ") is an IPA brewed with "
                + beerBrewingProcess() + " and " + bottlingProcess();
    }


    @Override
    public String bottlingProcess() {
        return "bottled in a " + getTypeOfBottle().displayName()
                + " under low-oxygen conditions to preserve hop aroma.";
    }
}
