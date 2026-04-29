/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dungv5250606;

/**
 *
 * @author hmdun
 */
public class Triangle implements Shape {
    private Point a, b, c;

    public Triangle(Point a, Point b, Point c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    private double side(Point p1, Point p2) {
        return p1.distance(p2);
    }

    @Override
    public double perimeter() {
        return side(a, b) + side(b, c) + side(c, a);
    }

    @Override
    public double area() {
        double p = perimeter() / 2;
        return Math.sqrt(p * (p - side(a, b)) * (p - side(b, c)) * (p - side(c, a)));
    }

    @Override
    public double distance(Point p) {
        return getCenter().distance(p);
    }

    @Override
    public void move(double dx, double dy) {
        a.move(dx, dy);
        b.move(dx, dy);
        c.move(dx, dy);
    }

    @Override
    public void rotate(double angle) {
        a.rotate(angle);
        b.rotate(angle);
        c.rotate(angle);
    }

    @Override
    public void zoom(double ratio) {
        a.zoom(ratio);
        b.zoom(ratio);
        c.zoom(ratio);
    }

    @Override
    public Point getCenter() {
        return new Point(
            (a.getX() + b.getX() + c.getX()) / 3,
            (a.getY() + b.getY() + c.getY()) / 3
        );
    }

    @Override
    public String toString() {
        return "Triangle[" + a + "," + b + "," + c + "]";
    }
}
