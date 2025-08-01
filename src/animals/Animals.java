/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package animals;

import java.util.Scanner;

public class Animals {
    
static int choice = 0;
static int select = 0;  

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        do {
            System.out.println("===================================");
            System.out.println("=======   Animals  Planet   =======");
            System.out.println("===================================");
            System.out.println("[1] Cat");
            System.out.println("[2] Bied");
            System.out.println("[3] Fish");
            System.out.println("[4] Frog");
            System.out.println("Enter choice : ");
            choice = scan.nextInt();

            switch (choice) {
                case 1:
                    Cat cat = new Cat();
                    System.out.println("Enter name : ");
                    cat.setName(scan.next());
                    System.out.println("Enter species : ");
                    cat.setSpecies(scan.next());
                    System.out.println("Enter habitat : ");
                    cat.setHabitat(scan.next());
                    while (select <4) {
                        System.out.println("Enter selection");
                        select = scan.nextInt();
                        if (select == 1) {
                            cat.intrudca();
                        }else if (select == 2) {
                            cat.sound();
                        }else if (select == 3) {
                            cat.move();
                        }
                    }
                    break;
                case 2:
                    Bird bird = new Bird();
                    System.out.println("Enter name : ");
                    bird.setName(scan.next());
                    System.out.println("Enter species : ");
                    bird.setSpecies(scan.next());
                    System.out.println("Enter habitat : ");
                    bird.setHabitat(scan.next());
                    while (select <4) {
                        System.out.println("Enter selection");
                        select = scan.nextInt();
                        if (select == 1) {
                            bird.intrudca();
                        }else if (select == 2) {
                            bird.sound();
                        }else if (select == 3) {
                            bird.move();
                        }
                    }
                    break;
                case 3:
                    Fish fish = new Fish();
                    System.out.println("Enter name : ");
                    fish.setName(scan.next());
                    System.out.println("Enter species : ");
                    fish.setSpecies(scan.next());
                    System.out.println("Enter habitat : ");
                    fish.setHabitat(scan.next());
                    while (select <4) {
                        System.out.println("Enter selection");
                        select = scan.nextInt();
                        if (select == 1) {
                            fish.intrudca();
                        }else if (select == 2) {
                            fish.sound();
                        }else if (select == 3) {
                            fish.move();
                        }
                    }
                    break;
                case 4:
                    Frog frog = new Frog("Keroro","blueFrog","Around");
                    System.out.println("Enter name : ");
                    frog.setName(scan.next());
                    System.out.println("Enter species : ");
                    frog.setSpecies(scan.next());
                    System.out.println("Enter habitat : ");
                    frog.setHabitat(scan.next());
                    while (select <4) {
                        System.out.println("Enter selection");
                        select = scan.nextInt();
                        if (select == 1) {
                            frog.intrudca();
                        }else if (select == 2) {
                            frog.sound();
                        }else if (select == 3) {
                            frog.move();
                        }
                    }
                    break;
                case 5:
                    System.exit(0);
                    break;
                default:
                    System.out.println("invalid your choice ");
                    break;

            }

        } while (choice < 5);
       Frog frog = new Frog("Keroro","blueFrog","Around");
       frog.intrudca();
       
    }

}
