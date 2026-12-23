package Testing;

public class oop {
    void myMethod(int k){
        System.out.println("hello my name is pankaj");
    }
    boolean myMethod(int kl,int l){
        System.out.println("hello my name is rohit");
        return true;
    }
}

class Animal {
    Animal() {
        System.out.println("Animal constructor called");
    }

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    Dog() {
        super(); // Calls the parent class constructor.
    }

    // Method overriding: Dog provides its own implementation of sound().
    @Override
    void sound() {
        System.out.println("Dog barks");
        super.sound(); // Calls the parent class's sound() method.

    }
}

class MethodOverridingExample {
    public static void main(String[] args) {
        Animal animal = new Dog();

        animal.sound(); // Calls Dog's overridden method at runtime.
    }
}
