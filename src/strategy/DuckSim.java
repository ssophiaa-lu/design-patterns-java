package strategy;

interface QuackBehavior {
    void quack();
}

class Quack implements QuackBehavior {
    public void quack() { System.out.println("Quack!"); }
}

class Squeak implements QuackBehavior {
    public void quack() { System.out.println("Squeak!"); }
}

class MuteQuack implements QuackBehavior {
    public void quack() { System.out.println("(silence)"); }
}

interface FlyBehavior {
    void fly();
}
class FlyWithWings implements FlyBehavior {
    public void fly() {
        System.out.println("flying with wings");
    }
}
class FlyNoWay implements FlyBehavior {
    public void fly() {
        System.out.println("can't fly");
    }
}

abstract class Duck {
    QuackBehavior quackBehavior;
    FlyBehavior flyBehvaior;

    abstract void display();

    void performQuack() {
        quackBehavior.quack();
    }

    void performFly() {
        flyBehvaior.fly();
    }

    void swim() { System.out.println("All ducks float, even decoys."); }
}

class MallardDuck extends Duck {
    MallardDuck() {
        // choose quack behavior and fly behavior
        quackBehavior = new Quack();
        flyBehvaior = new FlyWithWings();
    }

    void display() { System.out.println("I'm a mallard duck."); }
}

public class DuckSim {
    public static void main(String[] args) {

        Duck mallardDuck = new MallardDuck();
        mallardDuck.display();
        mallardDuck.performQuack();
        mallardDuck.performFly();
    }
}