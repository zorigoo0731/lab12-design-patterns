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