package Q2;

import java.util.Scanner;

class Pet {
    String name;

    Pet(String name) {
        this.name = name;
    }

    // Method to return type (default Pet)
    public String getType() {
        return "Pet";
    }
}

class Dog extends Pet {
    Dog(String name) {
        super(name);
    }

    @Override
    public String getType() {
        return "Dog";
    }
}

class Cat extends Pet {
    Cat(String name) {
        super(name);
    }

    @Override
    public String getType() {
        return "Cat";
    }
}

public class MainClass {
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
                pets[count] = new Dog(name);
            } else if (type == 'c') {
                pets[count] = new Cat(name);
            } else {
                System.out.println("Invalid type");
                continue;
            }
            count++;
        }

        System.out.println("\nPet List:");
        for (int i = 0; i < count; i++) {
            System.out.println(pets[i].name + " : " + pets[i].getType());
        }

        input.close();
    }
}
