package org.example;

import java.util.ArrayList;

public class Box<T>{
    private ArrayList<T> itens = new ArrayList<>();

    public Box() {
    }

    public void addItem(T item){
        itens.add(item);
    }

    public void removeItem(T item){
        itens.remove(item);
    }

    public void showItem(){
        for(T item : itens){
            System.out.println(item.toString());
        }
    }
}
