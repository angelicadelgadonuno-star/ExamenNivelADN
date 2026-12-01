package Brewery;

import java.util.ArrayList;
import java.util.List;

public class Brewery {

    private final List<Beer> beers = new ArrayList<>();

    public void addBeer(Beer beer) {
        if (beer == null) {
            throw new IllegalArgumentException("Beer cannot be null.");
        }
        beers.add(beer);
    }

    public List<Beer> getAllBeers() {
        return List.copyOf(beers);
    }

    public List<Beer> getBeersAboveAlcoholVolume(double percentage) {
        return beers.stream().filter(beer -> beer.getAlcoholVolume() > percentage).toList();
    }
}
