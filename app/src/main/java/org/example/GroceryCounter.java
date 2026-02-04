package org.example;

public class GroceryCounter {

    int grocery_counter;
    int overflow_counter;

    GroceryCounter(){
        grocery_counter = 0;
        overflow_counter = 0;
    }

    private void add(int amount){
        grocery_counter+=amount;
        if(grocery_counter > 9999){
            grocery_counter %= 10000;
            overflow_counter++;
        }
    }


    void tens(){
       add(1000);
    }

    void ones(){
        add(100);
    }

    void tenths(){
        add(10);
    }

    void hundreths(){
      add(1);
    }

    String total(){
       int dollars = grocery_counter / 100;
       int cents = grocery_counter % 100;
        return String.format("$%d.%02d",dollars, cents);
    }

    int overflows(){
        return overflow_counter;
    }

    void clear(){
        grocery_counter = 0;
        overflow_counter = 0;
    }

}

