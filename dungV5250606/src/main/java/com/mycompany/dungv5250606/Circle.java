/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dungv5250606;

/**
 *
 * @author hmdun
 */
public class Circle implements Shape {
    private Point center;
    private double radius;

    public Circle(Point center, double radius) {
        this.center = center;
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public double distance(Point p) {
        return center.distance(p);
    }

    @Override
    public void move(double dx, double dy) {
        center.move(dx, dy);
    }

    @Override
    public void rotate(double angle) {
        center.rotate(angle);
    }

    @Override
    public void zoom(double ratio) {
        radius *= ratio;
        center.zoom(ratio);
    }

    @Override
    public Point getCenter() {
        return center;
    }

    @Override
    public String toString() {
        return "Circle(" + center + ", r=" + radius + ")";
    }
}