package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point point) {
        points.add(point);
    }

    public double calculatePerimeter() {
        double perimeter = 0;

        for (int i = 0; i < points.size(); i++) {
            int next = (i + 1) % points.size();
            perimeter += points.get(i).distance(points.get(next));
        }

        return perimeter;
    }

    public double getAverageSide() {
        return calculatePerimeter() / points.size();
    }

    public double getLongestSide() {
        double longest = 0;

        for (int i = 0; i < points.size(); i++) {
            int next = (i + 1) % points.size();
            double side = points.get(i).distance(points.get(next));

            if (side > longest) {
                longest = side;
            }
        }

        return longest;
    }
}