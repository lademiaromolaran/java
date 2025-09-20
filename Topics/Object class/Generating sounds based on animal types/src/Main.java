// Java code template starts here

import java.util.*;

public class Main {

    // Define Animal class here
    static class Animal {
        private String name;

        Animal(){
        }

        public void setName(String name) {
            this.name = name;
        }

        public void sound() {
            System.out.println("Animal Sound");
        }
    }

    // Define Dog class here
    static class Dog extends Animal {

        Dog(String name){
            super();
            setName(name);
        }
        public void sound(){
            System.out.println("Bark!");
        }
    }

    // Define Cat class here
    static class Cat extends Animal {

        Cat(String name){
            super();
            setName(name);
        }

        public void sound(){
            System.out.println("Meow!");
        }

    }

    public static void main(String[] args) {

        // In this section, you need to add code to receive input
        // and create the corresponding animal object
        Scanner scanner = new Scanner(System.in);
        String typeName = scanner.nextLine();
        String name = scanner.nextLine();

        // Replace the placeholders with the appropriate calls
        if(typeName.equals("Dog")) {
            Dog d = new Dog(name);
            d.sound();

        } else if(typeName.equals("Cat")) {
            Cat c = new Cat(name);
            c.sound();

        } else {
            System.out.println("Animal type not recognized");
        }
    }
} 

// Java code template ends here