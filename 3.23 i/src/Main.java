public class Main {
    public static void main(String [] args){
        Coffee myCoffee = new Coffee();
        myCoffee.name = "Cappuccino";
        myCoffee.cost = 99999;
        myCoffee.sugar = "zero";

        Coffee myCoffee2 = new Coffee();
        myCoffee2.name = "American-style coffee";
        myCoffee2.cost = 1;
        myCoffee2.sugar = "full";
        System.out.println(myCoffee2.cost);
        System.out.println(myCoffee.cost);
    }}