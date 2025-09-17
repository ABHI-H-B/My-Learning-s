interface Shape {
    void draw();
}
class Rectangle implements Shape {
    int width, height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void draw() {
        System.out.println("Drawing Rectangle: " + width + "x" + height);
    }
}


class Circle implements Shape {
    int radius;

    Circle(int radius) {
        this.radius = radius;
    }

    public void draw() {
        System.out.println("Drawing Circle with radius: " + radius);
    }
}
class DrawingTool {
    public void drawShape(Shape shape) {
        shape.draw(); 
    }
}


public class OpenClosedPrinciple {
    public static void main(String[] args) {
        DrawingTool tool=new DrawingTool();
        Shape rectangle= new Rectangle(9, 8);
        Shape circle=new Circle(7);
        tool.drawShape(circle);
        tool.drawShape(rectangle);
    }
    
}
