/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animals;

/**
 *
 * @author 344_1
 */
public class Frog extends Cat{
    public Frog (String paraName,String paraSpecies,String paraHabitat){
        setName(paraName);
        setSpecies(paraSpecies);
        setHabitat(paraHabitat);   
    }
    @Override
    public void sound() {
        System.out.println("Karo karo !");
    }
    @Override
    public void move() {
        System.out.println("Swim !");
        System.out.println("Walk !");
        System.out.println("Jump !");
    }
}
