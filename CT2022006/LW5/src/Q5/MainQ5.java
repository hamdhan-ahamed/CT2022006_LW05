package Q5;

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

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return getName() + " - Dog - Weight: " + weight;
    }
}

class Cat extends Pet {
    private String coatColor;

    Cat(String name, String coatColor) {
        super(name);
        this.coatColor = coatColor;
    }

    public String getCoatColor() {
        return coatColor;
    }

    public void setCoatColor(String coatColor) {
        this.coatColor = coatColor;
    }

    @Override
    public String toString() {
        return getName() + " - Cat - Coat Color: " + coatColor;
    }
}

public class MainQ5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Pet[] pets = new Pet[100];
        Dog[] dogs = new Dog[100];   // extra array for dogs only
        int petCount = 0;
        int dogCount = 0;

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
                Dog d = new Dog(name, weight);
                pets[petCount] = d;
                dogs[dogCount] = d;   // store reference in dog array
                dogCount++;
            } else if (type == 'c') {
                System.out.print("Enter coat color of cat: ");
                String coatColor = input.nextLine();
                pets[petCount] = new Cat(name, coatColor);
            } else {
                System.out.println("Invalid type");
                continue;
            }
            petCount++;
        }

        // Print cats first
        System.out.println("\nPet List ");
        for (int i = 0; i < petCount; i++) {
            if (pets[i] instanceof Cat) {
                System.out.println(pets[i]);
            }
        }

        // Then print dogs
        for (int i = 0; i < petCount; i++) {
            if (pets[i] instanceof Dog) {
                System.out.println(pets[i]);
            }
        }

        // Calculate average, min, max weight of dogs using dog array
        if (dogCount > 0) {
            double sum = 0;
            double min = dogs[0].getWeight();
            double max = dogs[0].getWeight();

            for (int i = 0; i < dogCount; i++) {
                double w = dogs[i].getWeight();
                sum += w;
                if (w < min) min = w;
                if (w > max) max = w;
            }

            double avg = sum / dogCount;

            System.out.println("\nDog Weight Statistics:");
            System.out.println("Average weight: " + avg + " Kg");
            System.out.println("Minimum weight: " + min + " Kg");
            System.out.println("Maximum weight: " + max + " Kg");
        } else {
            System.out.println("\nNo dogs entered.");
        }

        input.close();
    }
}
