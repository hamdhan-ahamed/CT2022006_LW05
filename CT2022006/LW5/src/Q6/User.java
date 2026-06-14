package Q6;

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

public class User {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Pet[] pets = new Pet[100];
        Dog[] dogs = new Dog[100];
        Cat[] cats = new Cat[100];
        int petCount = 0, dogCount = 0, catCount = 0;

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Cat");
            System.out.println("2. Add Dog");
            System.out.println("3. Remove Cat");
            System.out.println("4. Remove Dog");
            System.out.println("0. Quit");
            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(input.nextLine());

            if (choice == 0) {
                break;
            }

            switch (choice) {
                case 1: // Add Cat
                    System.out.print("Enter cat name: ");
                    String catName = input.nextLine();
                    System.out.print("Enter coat color: ");
                    String coatColor = input.nextLine();
                    Cat c = new Cat(catName, coatColor);
                    pets[petCount++] = c;
                    cats[catCount++] = c;
                    break;

                case 2: // Add Dog
                    System.out.print("Enter dog name: ");
                    String dogName = input.nextLine();
                    System.out.print("Enter weight: ");
                    double weight = Double.parseDouble(input.nextLine());
                    Dog d = new Dog(dogName, weight);
                    pets[petCount++] = d;
                    dogs[dogCount++] = d;
                    break;

                case 3: // Remove Cat
                    System.out.print("Enter cat name to remove: ");
                    String removeCat = input.nextLine();
                    for (int i = 0; i < catCount; i++) {
                        if (cats[i].getName().equals(removeCat)) {
                            // shift cats array
                            for (int j = i; j < catCount - 1; j++) {
                                cats[j] = cats[j + 1];
                            }
                            catCount--;
                            break;
                        }
                    }
                    // also remove from pets
                    for (int i = 0; i < petCount; i++) {
                        if (pets[i].getName().equals(removeCat)) {
                            for (int j = i; j < petCount - 1; j++) {
                                pets[j] = pets[j + 1];
                            }
                            petCount--;
                            break;
                        }
                    }
                    break;

                case 4: // Remove Dog
                    System.out.print("Enter dog name to remove: ");
                    String removeDog = input.nextLine();
                    for (int i = 0; i < dogCount; i++) {
                        if (dogs[i].getName().equals(removeDog)) {
                            // shift dogs array
                            for (int j = i; j < dogCount - 1; j++) {
                                dogs[j] = dogs[j + 1];
                            }
                            dogCount--;
                            break;
                        }
                    }
                    // also remove from pets
                    for (int i = 0; i < petCount; i++) {
                        if (pets[i].getName().equals(removeDog)) {
                            for (int j = i; j < petCount - 1; j++) {
                                pets[j] = pets[j + 1];
                            }
                            petCount--;
                            break;
                        }
                    }
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

            // Show current list after each operation
            System.out.println("\nCurrent Pet List:");
            for (int i = 0; i < petCount; i++) {
                System.out.println(pets[i]);
            }
        }

        input.close();
    }
}
