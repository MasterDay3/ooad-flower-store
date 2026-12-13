package ua.edu.ucu.apps.flowerstore.store;

import java.util.ArrayList;
import java.util.List;
import ua.edu.ucu.apps.flowerstore.flower.Flower;

public class Store {
    private final List<Flower> flowers = new ArrayList<>();

    public void add(Flower flower) {
        if (flower == null) {
            throw new IllegalArgumentException("flower is required");
        }
        flowers.add(flower);
    }

    public List<Flower> search(FlowerSpec spec) {
        List<Flower> found = new ArrayList<>();
        for (Flower flower : flowers) {
            if (spec.matches(flower)) {
                found.add(flower);
            }
        }
        return found;
    }
}
