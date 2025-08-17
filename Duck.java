public abstract class  Duck {
    public  FlyBehavior flyBehavior;
    public  QuackBehavior quackBehavior;

    public Duck(){}

    public void setFlyBehavior(FlyBehavior fb){
        flyBehavior = fb;
    }

    public abstract void display();

    public void performFly(){
        flyBehavior.fly();
    }

    public void performQuack(){
        quackBehavior.quack();
    }
}
