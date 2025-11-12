public class Store {
//    9. Book Store
//
//    Goal: Constructor + method using multiple objects.
//    Instructions:
//
//    Class Book with attributes: title, author, price
//
//    Constructor for initialization
//
//    Method c → prints info
//
//    Create 3 book objects and display their details
    String title;
    String author;
    double price;
    public Store(String title, String author, double price){
        this.title = title;
        this.author = author;
         this.price = price;
    }

    void displayinfo(){
        System.out.println("title: " +title +"by: " + author + "price: " + price);
    }
}
