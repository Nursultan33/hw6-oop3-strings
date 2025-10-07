public class Cat {
    private String name;
    private int appetite;
    private boolean fullness;

    public String getName() {
        return name;
    }

    public int getAppetite() {
        return appetite;
    }

    public boolean getFullness() {
        return fullness;
    }

    public Cat(String name, int appetite) {
        this.name = name;
        this.appetite = appetite;
        this.fullness = false;
    }

    public void eat(Plate plate) {
        if (plate.isThereAFood(this) && plate.getFood() >= appetite) {
            plate.setFood(plate.getFood() - appetite);
            System.out.println(name + " поел");
            fullness = true;
            return;
        }
        System.out.println(name + " не поел, не хватает еды");
        fullness = false;
    }

}
