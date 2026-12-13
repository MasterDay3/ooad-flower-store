package ua.edu.ucu.apps.flowerstore.store;

import ua.edu.ucu.apps.flowerstore.flower.Flower;

/** Several flowers of one kind. Keeps its own copy of the flower. */
public class FlowerPack {
    private final Flower flower;
    private final int quantity;

    public FlowerPack(Flower flower, int quantity) {
        if (flower == null) {
            throw new IllegalArgumentException("flower is required");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("quantity must not be negative");
        }
        this.flower = new Flower(flower);
        this.quantity = quantity;
    }

    /** A copy, so the pack's own flower cannot be changed from outside. */
    public Flower getFlower() {
        return new Flower(flower);
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return flower.getPrice() * quantity;
    }
}
