package org.example;

public class Fruit {
    private String nameFruit;
    private int quantity;

    public String getNameFruit() {
        return nameFruit;
    }

    public void setNameFruit(String nameFruit) {
        this.nameFruit = nameFruit;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Name: " + nameFruit + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
