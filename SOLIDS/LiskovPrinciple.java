interface Shape2 {
    int getArea();
}
class Rectangle implements Shape2 {
 int width;
  int height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getArea() {
        return width * height;
    }
}

class Square implements Shape2 {
int side;

    Square(int side) {
        this.side = side;
    }

    public int getArea() {
        return side * side;
    }
}

public class LiskovPrinciple {
    public static void main(String[] args) {
        Shape2 rect = new Rectangle(5, 10);
        Shape2 square = new Square(5);

        System.out.println("Rectangle area: " + rect.getArea());
        System.out.println("Square area: " + square.getArea()); 
    }
}
