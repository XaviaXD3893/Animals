/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animals;

/**
 *
 * @author 344_1
 */
public class Bird extends Fish{
    
    @Override
    public void sound() {
        System.out.println("Tweel");
    }
    @Override
    public void move() {
        System.out.println("Fly..."); 
    }
    
}
