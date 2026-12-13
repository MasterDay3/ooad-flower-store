package ua.edu.ucu.apps.flowerstore.flower;

/** A single flower: sepal length, colour, price and type. */
public class Flower {
    private double sepalLength;
    private FlowerColor color;
    private double price;
    private final FlowerType flowerType;

    public Flower() {
        this(FlowerType.ROSE);
    }

    public Flower(FlowerType flowerType) {
        if (flowerType == null) {
            throw new IllegalArgumentException("flower type is required");
        }
        this.flowerType = flowerType;
    }

    /** Copy constructor. */
    public Flower(Flower other) {
        this.sepalLength = other.sepalLength;
        this.color = other.color;
        this.price = other.price;
        this.flowerType = other.flowerType;
    }

    public double getSepalLength() {
        return sepalLength;
    }

    public void setSepalLength(double sepalLength) {
        if (sepalLength < 0) {
            throw new IllegalArgumentException("sepal length must not be negative");
        }
        this.sepalLength = sepalLength;
    }

    /** The hex code of the colour, or null if no colour is set. */
    public String getColor() {
        return color == null ? null : color.toString();
    }

    /** The colour itself, for comparisons (getColor() returns its hex code). */
    public FlowerColor getFlowerColor() {
        return color;
    }

    public void setColor(FlowerColor color) {
        if (color == null) {
            throw new IllegalArgumentException("colour must not be null");
        }
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("price must not be negative");
        }
        this.price = price;
    }

    public FlowerType getFlowerType() {
        return flowerType;
    }
}
