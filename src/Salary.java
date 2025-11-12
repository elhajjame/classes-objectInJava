import javax.xml.namespace.QName;

public class Salary {
//    8. Employee Salary
//
//    Goal: Constructor and basic calculation method.
//            Instructions:
//
//    Class Employee with attributes: name, salary
//
//    Constructor to initialize both
//
//    Methods:
//
//    annualSalary() → returns salary × 12
//
//    display() → shows details
    String name;
    double salary;

    public Salary(String name, double salary){
        this.name = name;
        this.salary = salary;
    }

    public double annualSalary(){
        return salary * 12;
    }

    void display(){
        System.out.println("Employee name: " +name+"annual salary: " + annualSalary());
    }
}
