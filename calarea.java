
abstract class Shape{
    abstract double calcArea(); 
}

class Circle extends Shape{
    private double radius;

    Circle(double radius){
        this.radius=radius;
    }
    @Override 
    double calcArea(){
        return Math.PI*radius*radius;
    }
}

class Square extends Shape{
    private double side;
    Square(double side){
        this.side=side;
    }
    @Override 
    double calcArea(){
        return side*side;
    }
}

class Rectangle extends Shape{
    private double length;
    private double width;

    Rectangle(double length,double width){
        this.length=length;
        this.width=width;
    }
    @Override 
    double calcArea(){
        return  length*width;
    }
}



public class calarea {



    public static void main(String[] args) {
    Shape shape;

        shape = new Circle(5);
        System.out.println("Circle Area: " + shape.calcArea());

        shape = new Rectangle(10, 4);
        System.out.println("Rectangle Area: " + shape.calcArea());

        shape = new Square(6);
        System.out.println("Square Area: " + shape.calcArea());
}    
}
