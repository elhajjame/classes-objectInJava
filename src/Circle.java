public class Circle {
//    6. Circle Measurements
//
//    Goal: Use constructor for initialization and formula methods.
//    Instructions:
//
//    Class Circle with attribute: radius
//
//    Constructor with one parameter
//
//    Methods:
//
//    getArea() → π × r²
//
//    getCircumference() → 2 × π × r
//
//    display() → prints results

    float radius;

    public Circle(float raduis){
        this.radius = raduis;
    }

    public double getArea(){
        return Math.PI*(radius * radius);

    }

    public double getCircumference(){
        return 2 * Math.PI * radius;

    }

    void display(){
        System.out.println("circle area: " + getArea());
        System.out.println("final result: " + getCircumference());
    }
}
