//print int to double//
/*class Main{
    public static void main(String[] args){
        int age= 18;
        double doubleage=age;
        System.out.println("doubleage="+doubleage);
    }
}*/
//print double to int//
/*class Main{
    public static void main(String[] args){
        double cgpa=8.79;
        int intcgpa=(int)cgpa;
        System.out.println("intcgpa="+intcgpa);
    }
}*/
//print A to Z int,char,float
/*class Main{
    public static void main(String[] args){
        for(int i=65;i<=90;i++){
            int ch=(char)i;
            System.out.println(ch+" ");
        }
    }
}*/
//print a to z int,char,float
/*class Main{
    public static void main(String[] args){
        for(int i=97;i<=122;i++){
            int ch=(char)i;
            System.out.println(ch+" ");

        }
    }
}*/
//print ternary operator(x)?y:z;
/*class Largest{
    public static void main(String[] args){
        int a=5;
        int b=6;
        int largest=(a>b)?a:b;
        System.out.println("Largest="+largest);
    }
}*/
//print using Scanner
/*import java.util.Scanner;
class MovieTicketBooking{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter costumername=");
        String costumername=sc.nextLine();
        System.out.println("Enter moviename=");
        String moviename=sc.nextLine();
        System.out.println("Enetr No of tickets=");
        int Nooftickets=sc.nextInt();
        System.out.println("Enter ticketprice=");
        int ticketprice=sc.nextInt();
        double totalAmount=Nooftickets*ticketprice;
        System.out.println("\n---Booking Details---");
        System.out.println("Costumer Name="+costumername);
        System.out.println("Movie Name="+moviename);
        System.out.println("No of tickets="+Nooftickets);
        System.out.println("Ticket price="+ticketprice);
        System.out.println("Total amount="+totalAmount);
    }
}*/
/*class Rectangle {
    double length;
    double breadth;
    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }
    double calculateArea() {
        return length * breadth;
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(10.5, 5.2);
        System.out.println("Length: " + r1.length);
        System.out.println("Breadth: " + r1.breadth);
        System.out.println("Area: " + r1.calculateArea());
    }
}*/

/*interface Animal{
void sound();
}
class Dog implements Animal{
public void sound(){
System.out.println("Dog barks");
}
public static void main(String[] args){
Dog d=new Dog();
d.sound();
}
}*/
//print Accessing parent class
/*class Parent{
    int age=50;
}
class Child extends Parent{
    int age=20;
    void display(){
        System.out.println(age);
        System.out.println(super.age);
    }
}
class Main{
    public static void main(String[] args){
        Child c=new Child();
        c.display();
    }
}*/
//print calling parent class method
/*class Parent{
    void display(){
        System.out.println("Parent method");
    }
}
class Child extends Parent{
    void display(){
        System.out.println("Child method");
    }
    void show(){
        display();
        super.display();
    }
}
class Demo{
    public static void main(String[] args){
        Child c=new Child();
        c.show();
    }
}*/
//task for accessing parent class
/*class Person{
    String name="Parent";
}
class Student extends Person{
    String name="Student";
    void display(){
        System.out.println("Student name:"+name);
        System.out.println("Parent name:"+super.name);
    }
}
class Main{
    public static void main(String[] args){
        Student s=new Student();
        s.display();

    }
}*/
//task for call parent method
/*class Vehicle {
    void start() {
        System.out.println("vehicle is starting");
    }
}
class Car extends Vehicle{
    void start(){
        System.out.println("Car is starting");
    }
    void show(){
        start();
        super.start();
    }
}
class Demo{
    public static void main(String[] args){
        Car c=new Car();
        c.show();
    }
}*/
//print multiple catch blocks
/*class Main{
    public static void main(String[] args){
        try{
            int[] numbers={10,20,30};
            int result=numbers[1]/0;
            System.out.println(numbers[5]);
        }
        catch (ArithmeticException e){
            System.out.println("Cannot divide by zero");
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array index");
        }
        catch(Exception e){
            System.out.println("Something vent wrong");
        }*/
//print use finally
/*import java.util.Scanner;
import java.util.InputMismatchException;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter a number");
            int num = sc.nextInt();
            System.out.println("Number:" + num);
        } catch (InputMismatchException e) {
            System.out.println("Please enter an integer");
        } finally {
            sc.close();
        }
    }
}*/
//parent constructor
/*class Employee{
    Employee(){
        System.out.println("Employee constructor");
    }
}
class Manager extends Employee{
    Manager(){
        super();
        System.out.println("Manger constructor");
    }
}
class Demo{
    public static void main(String[] args){
        Manager m=new Manager();
    }
}*/
// print parameterized parent constructor
/*class Person{
    String name;
    int age;
    Person(String name,int age){
        this.name=name;
        this.age=age;
    }
}
class Student extends Person {
    int rollno;
    Student(String name,int age,int rollno){
        super(name,age);
        this.rollno=rollno;
    }
    void display(){
    System.out.println("Name="+name);
    System.out.println("Age="+age);
    System.out.println("rollno="+rollno);
    }
}
    class Demo{
    public static void main(String[] args){
        Student s=new Student("Janu",18,101);
        s.display();
    }
}*/
//task ATM withdrawal
/*import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter a account balance");
            double balance = sc.nextDouble();
            System.out.println("Enter a withdrawal amount");
            double amount = sc.nextDouble();
            if (amount > balance) {
                System.out.println("Insufficient balance");
            } else {
                balance = balance - amount;
                System.out.println("Remaining balance=" + balance);
            }
        } catch (Exception e) {
            System.out.println("Inavlid");
        } finally {
            System.out.println("Transaction completed");
            sc.close();
        }
    }
} */
//program for throws
/*import java.io.FileReader;
import java.io.IOException;
class Demo{
    static void openStudentFile() throws IOException{
        FileReader file=new FileReader("Student.txt");
        System.out.println("File opened successfully");
        file.close();
    }
    public static void main(String[] args){
        try{
            openStudentFile();
        }
        catch(IOException e){
            System.out.println("Unable to open the file");
        }
    }
}*/
//checking file exists
/*import java.io.File;
class Demo{
    public static void main(String[] args){
        File file=new File("sample.txt");
        if(file.exists()){
            System.out.println("File exists");
        }
        else{
            System.out.println("File does not exist");
        }
    }
}*/
//getting file information
/*import java.io.File;
class Demo{
    public static void main(String[] args){
        File file=new File("sample.txt");
        if(file.exists()){
            System.out.println("File name:"+file.getName());
            System.out.println("File path:"+file.getAbsolutePath());
            System.out.println("File size:"+file.length()+"bytes");
            System.out.println("Can read:"+file.canRead());
            System.out.println("Can write:"+file.canWrite());
        }
    }
}*/
//reading the compile file
/*import java.io.FileReader;
class Demo{
    public static void main(String[] args){
        try{
            FileReader reader=new FileReader("Student.txt");
            int data;
            while((data=reader.read())!=-1){
                System.out.print((char)data);
            }
            reader.close();
        }
        catch(Exception e){
            System.out.println("Error occurred");
        }
    }
}*/
//creating file writer
/*import java.io.FileWriter;
class Demo{
    public static void main(String[] args){
        try{
            FileWriter writer=new FileWriter("Student.txt");
            writer.write("Hello students");
            writer.close();
            System.out.println("Data written successfully");
        }
        catch(Exception e){
            System.out.println("Error occurred");
        }
    }
}*/
//checking duplicate addition
/*import java.util.HashSet;
class Demo {
    public static void main(String[] args) {
        HashSet<Integer> employeeIds = new HashSet<>();
        System.out.println(employeeIds.add(101));
        System.out.println(employeeIds.add(310));
        System.out.println(employeeIds.add(101));
    }
}*/

