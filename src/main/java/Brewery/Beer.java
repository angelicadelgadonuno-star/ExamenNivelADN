package Brewery;

import java.time.LocalDate;

public abstract  class Beer {

    private final String beerName;
    private final double alcoholVolume;
    private final LocalDate manufactureDate;
    private final TypeOfBottle typeOfBottle;

    public Beer(String beerName, double alcoholVolume, LocalDate manufactureDate, TypeOfBottle typeOfBottle) {
        if (!isContainerAllowed(typeOfBottle)) {
            throw new IllegalArgumentException(
                    typeOfBottle + " not allowed for " + getClass().getSimpleName());
        }
        this.beerName = beerName;
        this.alcoholVolume = alcoholVolume;
        this.manufactureDate = manufactureDate;
        this.typeOfBottle = typeOfBottle;
    }

    public abstract boolean isContainerAllowed(TypeOfBottle type);

    public String getBeerName() {
        return beerName;
    }

    public double getAlcoholVolume() {
        return alcoholVolume;
    }

    public LocalDate getManufactureDate() {
        return manufactureDate;
    }

    public TypeOfBottle getTypeOfBottle() {
        return typeOfBottle;
    }

    public abstract String beerBrewingProcess();

    public abstract String getBeerRelevantInfo();

    @Override
    public String toString() {
        return "Beer{" +
                "beerName='" + beerName + '\'' +
                ", alcoholVolume=" + alcoholVolume +
                ", manufactureDate=" + manufactureDate +
                ", typeOfBottle=" + typeOfBottle +
                '}';
    }
}
