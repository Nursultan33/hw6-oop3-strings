public class Plate {
    private int capacity;
    private int food;

    public int getCapacity() {
        return capacity;
    }

    public int getFood() {
        return food;
    }

    public void setFood(int amount) {
        this.food = amount;
    }

    public Plate(int capacity) {
        this.capacity = capacity;
        this.food = capacity;
    }

    public void addFood(int food) {
        if (this.food + food > capacity) {
            this.food = capacity;
            return;
        }
        this.food += food;
    }

    public boolean isThereAFood(Cat cat) {
        if (this.food - cat.getAppetite() >= 0) {
            return true;
        }
        return false;
    }


}
