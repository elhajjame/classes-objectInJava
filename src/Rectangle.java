public class Rectangle {

//    3. Rectangle Area
//
//    Goal: Apply constructor values and simple computation.
//    Instructions:
//    Create a class Rectangle with:
//
//    Attributes: length, width
//
//    Constructor: with two parameters
//
//    Method: calculateArea() → returns the area
//
//    Method: display() → prints dimensions and area

    float length;
    float width;

    public Rectangle(float length, float width){
        this.length = length;
        this.width = width;
    }

    public float calculateArea(){
        float result = length * width;
        return result;
    }

    void display(){
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + calculateArea());
    }
}
