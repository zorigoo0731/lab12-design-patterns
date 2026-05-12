import java.util.ArrayList;

class Pet {
    public String name;

    public Pet(String name) {
        this.name = name;
    }

    public String speak() {
        return "Amitan duugaraw";
    }
}

class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    @Override
    public String speak() {
        return "How how";
    }
}

class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }

    @Override
    public String speak() {
        return "Meow meow";
    }
}

class Bird extends Pet {
    public Bird(String name) {
        super(name);
    }

    @Override
    public String speak() {
        return "Jiw jiw";
    }
}

class PetFactory {

    public static Pet createPet(String type, String name) {

        if (type.equalsIgnoreCase("dog")) {
            return new Dog(name);
        }

        if (type.equalsIgnoreCase("cat")) {
            return new Cat(name);
        }

        if (type.equalsIgnoreCase("bird")) {
            return new Bird(name);
        }

        return null;
    }
}

public class Lab12B {

    public static void main(String[] args) {

        ArrayList<Pet> pets = new ArrayList<>();

        pets.add(PetFactory.createPet("dog", "Banhar"));
        pets.add(PetFactory.createPet("cat", "Muur"));
        pets.add(PetFactory.createPet("bird", "Boljmor"));
        pets.add(PetFactory.createPet("dog", "Golog"));

        System.out.println("Lab 12B - Simple Factory Pattern");

        for (Pet p : pets) {
            System.out.println(p.name + " iin duu chimee: " + p.speak());
        }
    }
}