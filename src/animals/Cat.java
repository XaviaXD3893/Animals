/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animals;

/**
 *
 * @author 344_1
 */
public class Cat {
     private String name,species,habitat;
    public void setName(String paraName){
    this.name = paraName;
    }
    public void setSpecies(String paraSpecies){
    this.name = paraSpecies;
    }
    public void setHabitat(String paraHabitat){
    this.name = paraHabitat;
    }
    public String getName(){
        return this.name;
    }
    public String getSpecies(){
        return this.species;
    }
    public String getHabitat(){
        return this.habitat;
    }
    public void sound(){
        System.out.println("Meow");
    }
    public void move(){
        System.out.println("walk...");
    }
    public void intrudca(){
        System.out.println("Hello ! ");
        System.out.println("Myname's "+this.name+"\n my species is "+this.species+"\n i live in "+ this.habitat);
    }
    
}
