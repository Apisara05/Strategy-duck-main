```mermaid
classDiagram
    class FlyBehavior {
        <<interface>>
        +fly()
    }
    class QuackBehavior {
        <<interface>>
        +quack()
    }

    class FlyNoWay {
        +fly()
    }
    class FlyWithWings {
        +fly()
    }
    class MuteQuack {
        +quack()
    }
    class Quack {
        +quack()
    }
    class Squeak {
        +quack()
    }

    FlyBehavior <|.. FlyNoWay
    FlyBehavior <|.. FlyWithWings
    QuackBehavior <|.. MuteQuack
    QuackBehavior <|.. Quack
    QuackBehavior <|.. Squeak
```