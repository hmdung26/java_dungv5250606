/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dungv5250606;

/**
 *
 * @author hmdun
 */
public class Line implements Shape {
    private Point a, b;

    public Line(Point a, Point b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public double area() { return 0; }

    @Override
    public double perimeter() {
        return a.distance(b);
    }

    @Override
    public double distance(Point p) {
        return getCenter().distance(p);
    }

    @Override
    public void move(double dx, double dy) {
        a.move(dx, dy);
        b.move(dx, dy);
    }

    @Override
    public void rotate(double angle) {
        a.rotate(angle);
        b.rotate(angle);
    }

    @Override
    public void zoom(double ratio) {
        a.zoom(ratio);
        b.zoom(ratio);
    }

    @Override
    public Point getCenter() {
        return new Point(
            (a.getX() + b.getX()) / 2,
            (a.getY() + b.getY()) / 2
        );
    }

    @Override
    public String toString() {
        return "Line[" + a + ", " + b + "]";
    }
}