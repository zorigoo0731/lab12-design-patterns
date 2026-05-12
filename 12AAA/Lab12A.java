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

class PetManager {
    private static PetManager instance;

    private PetManager() {
    }

    public static PetManager getInstance() {
        if (instance == null) {
            instance = new PetManager();
        }
        return instance;
    }

    public void showPet(Pet pet) {
        System.out.println(pet.name + " iin duu chimee: " + pet.speak());
    }
}

public class Lab12A {
    public static void main(String[] args) {
        PetManager manager1 = PetManager.getInstance();
        PetManager manager2 = PetManager.getInstance();

        Dog dog = new Dog("Banhar");
        Cat cat = new Cat("Muur");
        Bird bird = new Bird("Boljmor");

        System.out.println("Lab 12A - Singleton Pattern");

        manager1.showPet(dog);
        manager1.showPet(cat);
        manager1.showPet(bird);

        if (manager1 == manager2) {
            System.out.println("manager1 ba manager2 neg object mon.");
        } else {
            System.out.println("manager1 ba manager2 oor object baina.");
        }
    }
}