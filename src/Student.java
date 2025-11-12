public class Student {
    String name;
    int age;
    String grade;

    public Student(String name, int age, String grade){
        this.name = name;
        this.age = age;
        this.grade = grade;
    }
    void dispalyInfo(){
        System.out.println("name: " + name);
        System.out.println("age: " + age);
        System.out.println("grade: " + grade);
    }

}
