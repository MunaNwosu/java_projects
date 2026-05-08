

public class Main {

    public static void main(String[] args) {
        BoxWithMaxWeight coffeeBox = new BoxWithMaxWeight(10);
        coffeeBox.add(new Item("Coffee Beans", 5));
        coffeeBox.add(new Item("Water Filter", 5));
        coffeeBox.add(new Item("Kettle", 5));

        System.out.println(coffeeBox.isInBox(new Item("Coffee Beans")));
        System.out.println(coffeeBox.isInBox(new Item("Water Filter")));
        System.out.println(coffeeBox.isInBox(new Item("Kettle")));


        OneItemBox box = new OneItemBox();


        box.add(new Item("Aeropress", 5));
        box.add(new Item("kopi luwak ", 5));



        System.out.println("\n" + box.isInBox(new Item("Aeropress")));
        System.out.println(box.isInBox(new Item("kopi luwak ")));
    }
}
