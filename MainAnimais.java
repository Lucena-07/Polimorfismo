/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animal.polimorfismo;

/**
 *
 * @author Admin
 */
public class MainAnimais {
    public static void main(String[] args) {
        // Polimorfismo: Referência do tipo Animal, objeto do tipo específico
        Animal animal1 = new Cachorro();
        Animal animal2 = new Gato();

        animal1.fazerSom(); // Chama o método do Cachorro
        animal2.fazerSom(); // Chama o método do Gato
    }
}