package Q1;

public class Pet {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String petName) {
        name = petName;
    }

    public String speak() {
        return "I'm your cuddly little pet.";
    }

    public static void main(String[] args) {

        Pet pet1 = new Cat();
        Pet pet2 = new Dog();

        System.out.println(pet1.speak());
        System.out.println(pet2.speak());
    }
}

class Cat extends Pet {
    @Override //polymorphism
    public String speak() {
        return "";
    }
}

class Dog extends Pet {
    @Override
    public String speak() {
        return "";
    }
}