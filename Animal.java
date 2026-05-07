/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animal.polimorfismo;

/**
 *
 * @author Admin
 */
class Animal {
    public void fazerSom() {
        System.out.println("Som genérico");
    }
}



class Gato extends Animal {
    @Override
    public void fazerSom() {
        System.out.println("Miau!");
    }
}