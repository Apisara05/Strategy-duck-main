public class RubberDuck extends Duck {
    public RubberDuck(){
        super.quackBehavior = new Squeak();
        super.flyBehavior = new FlyNoWay();
    }

    @Override
    public void display(){
        System.out.println("I'm a real Rubber duck");
    }
}
