public class CatMainApplication {
    public static void main(String[] args) {
        Cat[] cats= {
             new Cat("Barsik", 5),
             new Cat("Mysa", 3),
             new Cat("Kompot", 8)
        };
        Plate plate = new Plate(15);

        for (int i = 0; i < cats.length; i++) {
            System.out.println("Кот "+ cats[i].getName() + " сыт? " + cats[i].getFullness());
            cats[i].eat(plate);
            System.out.println("Кот "+ cats[i].getName() + " сыт? " + cats[i].getFullness());
        }
        System.out.println(plate.getFood());
        plate.addFood(20);
        System.out.println(plate.getFood());

    }
}
