/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dungv5250606;

/**
 *
 * @author hmdun
 */
public class Rectangle implements Shape {
    private Point a, b, c, d;

    public Rectangle(Point a, Point b, Point c, Point d) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }

    private double side(Point p1, Point p2) {
        return p1.distance(p2);
    }

    @Override
    public double area() {
        return side(a, b) * side(b, c);
    }

    @Override
    public double perimeter() {
        return 2 * (side(a, b) + side(b, c));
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
        d.move(dx, dy);
    }

    @Override
    public void rotate(double angle) {
        a.rotate(angle);
        b.rotate(angle);
        c.rotate(angle);
        d.rotate(angle);
    }

    @Override
    public void zoom(double ratio) {
        a.zoom(ratio);
        b.zoom(ratio);
        c.zoom(ratio);
        d.zoom(ratio);
    }

    @Override
    public Point getCenter() {
        return new Point(
            (a.getX() + c.getX()) / 2,
            (a.getY() + c.getY()) / 2
        );
    }

    @Override
    public String toString() {
        return "Rectangle[" + a + "," + b + "," + c + "," + d + "]";
    }
}