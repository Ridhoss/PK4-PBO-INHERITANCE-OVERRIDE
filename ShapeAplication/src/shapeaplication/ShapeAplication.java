/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package shapeaplication;

/**
 *
 * @author RIDHO
 */
public class ShapeAplication {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Shape s1 = new Shape();
        System.out.println(s1.toString());
        
        Circle c1 = new Circle();
        System.out.println(c1.toString());
        
        Rectangle r1 = new Rectangle();
        System.out.println(r1.toString());
        
        Square sq1 = new Square();
        System.out.println(sq1.toString());
    }
    
}
