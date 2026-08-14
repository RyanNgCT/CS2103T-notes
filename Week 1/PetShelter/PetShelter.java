public class PetShelter {
	// instead of having seperate arrays for Cats and Dogs
    private static Animal[] animals = new Animal[]{
            new Cat("Mittens"),
            new Cat("Snowball"),
            new Dog("Spot"),
            new Animal("Unknown")
	};
    public static void main(String[] args) {
        for (Animal a: animals){
            System.out.println(a.speak());
        }
    }
}