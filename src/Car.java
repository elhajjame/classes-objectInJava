gitpublic class Car {
//    5. Car Details
//
//    Goal: Combine attributes and multiple constructors.
//            Instructions:
//
//    Class Car with attributes: brand, model, year
//
//    Two constructors:
//
//    Default constructor → sets default values
//
//    Parameterized constructor → sets custom values
//
//    Method displayCar() → prints details

    String brand;
    String model;
    int year;

    public Car() {
        this.brand = "tesla";
        this.model = "saber";
        this.year = 2024;
    }

    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    void displayCar() {
        System.out.println("car model: " + model + ", car year: " + year);
    }

}
