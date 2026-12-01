package com.mycompany.ooprproj1;

abstract class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String makeSound();
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Bark";
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Meow";
    }
}

public class AnimalDemo {
    public static void main(String[] args) {
        Animal myDog = new Dog("Bruno");
        Animal myCat = new Cat("Luna");

        System.out.println(myDog.getName() + ": " + myDog.makeSound());
        System.out.println(myCat.getName() + ": " + myCat.makeSound());
    }
}
