/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package circleandcylinder;

/**
 *
 * @author RIDHO
 */
public class Cylinder extends Circle {

    private double height;

    public Cylinder() {
        this.height = 1.0;
    }

    public Cylinder(double height) {
        this.height = height;
    }

    public Cylinder(double radius, double height) {
        super(radius);
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public double getVolume() {
        return super.getArea() * height;
    }
    
    @Override
    public double getArea() {
        double luas = 2 * Math.PI * height + 2 * super.getArea();
        
        return luas;
    }
    
    @Override
    public String toString() {
        return "Cylinder: subclass of " + super.toString()
                + ", height = " + height;
    }
}
