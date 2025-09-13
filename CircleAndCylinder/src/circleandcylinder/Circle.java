/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package circleandcylinder;

/**
 *
 * @author RIDHO
 */
public class Circle {

    private double radius;
    private String color;

    public Circle() {
        this.radius = 1.0;
        this.color = "red";
    }

    public Circle(double r) {
        this.radius = r;
    }

    public Circle(double r, String col) {
        this.radius = r;
        this.color = col;
    }
    
    public double getRadius() {
        return radius;
    }

    public double getArea() {
        return radius * radius * Math.PI;
    }
    
    public String getColor(){
        return color;
    }

    public String toString() {
        return "Circle[radius = " + radius + ", Color = " + color + "]";
    }

}
