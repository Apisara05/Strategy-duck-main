public class MiniDuckSimulator {
    public  static void main(String[] args){

        Duck mallard = new MallardDuck();
        mallard.setFlyBehavior(new FlyQuick());
        mallard.performQuack();
        mallard.performFly();

        Duck rubber = new RubberDuck();
        rubber.performQuack();
        rubber.performFly();

        Duck decoyDuck = new DecoyDuck();
        decoyDuck.performFly();
        decoyDuck.performQuack();
    }
}

 