public class Product {
//    2. Product Details
//
//    Goal: Practice parameterized constructor and object creation.
//    Instructions:
//    Create a class Product with:
//
//    Attributes: id, name, price
//
//    Constructor: initializes all attributes
//
//    Method: displayProduct() → prints product details
//
//    Example:
//
//    Product p1 = new Product(101, "Laptop", 8500.0);
    int id;
    String name;
    double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    void displayProduct(){
        System.out.println("id: " + id + ", name: " + name + " ,price : " + price);
    }
}
