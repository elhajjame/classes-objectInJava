//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        // student information:
//        Student s1 = new Student("Ali", 20, "A");
//        s1.dispalyInfo();
//
//        // product Details:
//        Product p1 = new Product(101, "Laptop", 8500.0);
//        p1.displayProduct();
//
//        // rectangle area:
//        Rectangle rec = new Rectangle(20, 10);
//        rec.display();
//
//        // bank account:
//        BankAcc accObj = new BankAcc();
//        accObj.deposit(2000);
//        accObj.withdraw(1000);
//        accObj.displayBalance();
//
//        //5. Car Details:
//        Car carDetails = new Car("dacia", "logan", 2025);
//        carDetails.displayCar();
//
//        //6. circle Measurements:
//        Circle mesur = new Circle(6);
//        mesur.display();
//
//        //7. movie rating:
//        Rating moviedet = new Rating("pulp fiction", 9);
//        moviedet.displayRating();
//
//        //8.Employee Salary:
//        Salary employee = new Salary("mehdi", 10000);
//        employee.display();
//
//        //9. book store:
//        Store bookone = new Store("nothing", "mehdi", 99 );
//        bookone.displayinfo();
//
//        //10. Temperature Conversion:
//        Converter Fahrenheit = new Converter(40);
//        Fahrenheit.displayFahrenheit();

        Book book1 = new Book("The Fellowship of the Ring","J. R. R. Tolkie", 99.00);
        Book book2 = new Book("The Two Towers", "J. R. R. Tolkie", 199.00);
        Book book3 = new Book("The Return of the King", "J. R. R. Tolkie", 150.00);

        Book [] books ={book1, book2, book3};

        //System.out.println(book1.displayBook());
        Library library = new Library("Beni Mellal library", books);
        library.displayLibrary();

        // so key points :
        //** Books can exist independently (b1, b2, b3) → aggregation.
        //
        //** Library uses the books but doesn’t destroy them if deleted.
    }
}
