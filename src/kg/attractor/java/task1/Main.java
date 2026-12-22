package kg.attractor.java.task1;

public class Main {

    public static void main(String[] args) {

        var cats = Cat.makeCats(10);
        Printer.print(cats);

        cats.sort(Cat::byBreed);
        Printer.print(cats);

        cats.sort(Cat::byNameAndAge);
        Printer.print(cats);

        cats.removeIf(cat -> cat.getColor() == Cat.Color.GINGER);
        Printer.print(cats);

        cats.removeIf(cat -> cat.getName().length() == 5);
        Printer.print(cats);
    }
}
