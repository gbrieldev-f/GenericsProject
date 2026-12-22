package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Fruit apple = new Fruit();
        apple.setNameFruit("Apple");
        apple.setQuantity(3);
        Fruit banana = new Fruit();
        banana.setNameFruit("Banana");
        banana.setQuantity(1);
        Drink orange = new Drink();
        orange.setName("Orange Juice");
        orange.setQuantity(500.0);
        Food chocolate = new Food();
        chocolate.setName("Chocolate");
        chocolate.setWeight(300.0);

        Box<Object> b = new Box<>();
        b.addItem(apple);
        b.addItem(banana);
        b.addItem(orange);
        b.addItem(chocolate);

        b.showItem();

    }
}
