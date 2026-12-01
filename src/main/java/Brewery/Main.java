package Brewery;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

    Brewery breweryBeer = new Brewery();

        breweryBeer.addBeer(new Lager("Pilsen Gold", 4.8,LocalDate.of(2024, 3, 10), TypeOfBottle.GLASS_BOTTLE, 9.5));
        breweryBeer.addBeer(new Lager("Summer Draft", 5.2, LocalDate.of(2024, 4, 2), TypeOfBottle.CAN, 10.0));
        breweryBeer.addBeer(new IPA("Hop Burst", 6.5, LocalDate.of(2024, 2, 15), TypeOfBottle.GLASS_BOTTLE, 120.0));
        breweryBeer.addBeer(new IPA("Citrus Punch", 5.8, LocalDate.of(2024, 5, 1), TypeOfBottle.CAN, 90.0));
        breweryBeer.addBeer(new Stout("Midnight Velvet", 7.2, LocalDate.of(2024, 1, 20), TypeOfBottle.KEG, "Roasted Barley"));
        breweryBeer.addBeer(new Stout("Coffee Storm", 4.5, LocalDate.of(2024, 6, 5), TypeOfBottle.KEG, "Chocolate"));

        System.out.println("=== Beers Relevant Info ===\n");
        breweryBeer.getAllBeers().forEach(beer -> System.out.println(beer.getBeerRelevantInfo()));

        System.out.println("\n === Beers above 5% alcohol volume ===");
        breweryBeer.getBeersAboveAlcoholVolume(5.0)
                .forEach(beer -> System.out.println(beer.getBeerName()
                        + ", ABV " + beer.getAlcoholVolume() + " %"));

}
}