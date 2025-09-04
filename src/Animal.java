public class Animal {
    void eat() {
        System.out.println("Eat method");
    }

    void run() {
        System.out.println("Run method");
    }
}


class Cat extends Animal {
    //IS-A inheritance relationship
    //Parent Child
    void speed() {
        System.out.println("cat speed method");
    }

    public static void main(String[] args) {
        System.out.println("Inheritance Tutorial");
        Cat cat = new Cat();
        cat.eat();
        cat.run();

    }
}


class Horse extends Cat {

    public static void main(String[] args) {
        System.out.println("Inheritance Tutorial");
        Horse horse = new Horse();
        horse.eat();
        horse.run();
        horse.speed();
    }
}


//Theory
//Types of inheritance
//Single level inheritance (Class A-->Class B) A's properties inherits in B
//Multi Level (Class A ---> Class B --->Class C) A's properties inherits in B and B's properties inherits in C
//Hirarical Inheritance  (Class A ---> Class B and Class C) A's properties inherits in B and c at same time
//Multiple (Class A and Class B --->Class C)
//Multi Level (Class A ---> Class B --->Class C) A's properties inherits in B and B's properties inherits in C
//Hybrid inheritance (Combination of any of two inheritance)