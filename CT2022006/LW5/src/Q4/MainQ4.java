package Q4;

import java.util.Scanner;

class Pet {
    String name;

    Pet(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Dog extends Pet {
    private double weight;

    Dog(String name, double weight) {
        super(name);
        this.weight = weight;
    }

    // Accessor
    public double getWeight() {
        return weight;
    }

    // Mutator
    public void setWeight(double weight) {
        this.weight = weight;
    }
}

class Cat extends Pet {
    private String coatColor;

    Cat(String name, String coatColor) {
        super(name);
        this.coatColor = coatColor;
    }

    // Accessor
    public String getCoatColor() {
        return coatColor;
    }

    // Mutator
    public void setCoatColor(String coatColor) {
        this.coatColor = coatColor;
    }
}

public class MainQ4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Pet[] pets = new Pet[100];
        int count = 0;

        while (true) {
            System.out.print("Enter name or ('STOP' to end): ");
            String name = input.nextLine();

            if (name.equals("STOP")) {
                break;
            }

            System.out.print("Enter type (‘c’ for cat and ‘d’ for dog): ");
            char type = input.nextLine().charAt(0);

            if (type == 'd') {
                System.out.print("Enter weight of dog: ");
                double weight = Double.parseDouble(input.nextLine());
                pets[count] = new Dog(name, weight);
            } else if (type == 'c') {
                System.out.print("Enter coat color of cat: ");
                String coatColor = input.nextLine();
                pets[count] = new Cat(name, coatColor);
            } else {
                System.out.println("Invalid type");
                continue;
            }
            count++;
        }

        // Print cats first
        System.out.println("\nPet List ");
        for (int i = 0; i < count; i++) {
            if (pets[i] instanceof Cat) {
                Cat c = (Cat) pets[i];
                System.out.println(c.getName() + " - Cat - Coat Color: " + c.getCoatColor());
            }
        }

        // Then print dogs
        for (int i = 0; i < count; i++) {
            if (pets[i] instanceof Dog) {
                Dog d = (Dog) pets[i];
                System.out.println(d.getName() + " - Dog - Weight: " + d.getWeight() + "Kg");
            }
        }

        input.close();
    }
}
