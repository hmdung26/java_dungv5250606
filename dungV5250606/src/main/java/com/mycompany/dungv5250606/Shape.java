/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dungv5250606;

/**
 *
 * @author hmdun
 */

public interface Shape {
    double area();
    double perimeter();
    double distance(Point p);

    void move(double dx, double dy);
    void rotate(double angle); // độ
    void zoom(double ratio);

    Point getCenter();
}