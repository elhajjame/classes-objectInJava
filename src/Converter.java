public class Converter {
//    10. Temperature Conversion
//
//    Goal: Practice constructor and calculation in methods.
//    Instructions:
//
//    Class Temperature with attribute: celsius
//
//    Constructor to set value
//
//    Methods:
//
//    toFahrenheit() → returns (celsius * 9/5) + 32
//
//    display() → prints both Celsius and Fahrenheit

    double celsius;

    public Converter(double celsius){
        this.celsius = celsius;
    }

    double toFahrenheit(){
        return (celsius * 9/5) + 32;
    }

    void displayFahrenheit(){
        System.out.println(toFahrenheit());
    }
}
