package exercise_refactored;

public class Pool {
    public void run() {
        Duck donaldDuck = new Duck();
        ElectronicDuck electricDuck = new ElectronicDuck();
        electricDuck.turnOn();

        quack(donaldDuck);
        swim(donaldDuck);

        quack(electricDuck);
        swim(electricDuck);
    }

    private void quack(IQuackable quackable) {
        quackable.quack();
    }

    private void swim(ISwimmable swimmable) {
        swimmable.swim();
    }

    public static void main(String[] args) {
        Pool pool = new Pool();
        pool.run();
    }
}
