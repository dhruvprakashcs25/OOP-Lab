# Object-Oriented Programming with Java — Lab Report

**Name:** Dhruv Prakash | **USN:** `1BM25CS114`

Download the Word document version of this report: **[OOP_Lab_Report_1BM25CS114.docx](./OOP_Lab_Report_1BM25CS114.docx)**

## Index

| Lab # | Unit | Program | Source Code | Output |
|---|---|---|---|---|
| 2 | 1 | [Program 2: Student Details](#program-2-student-details) | [`Student.java`](Program_02_StudentDetails/Student.java) | [Screenshot](Program_02_StudentDetails/Student_Output.png) |
| 3 | 1 | [Program 3: Books Management System](#program-3-books-management-system) | [`Main.java`](Program_03_BooksManagementSystem/Main.java) | [Screenshot 1](Program_03_BooksManagementSystem/Book_Output_1.png), [Screenshot 2](Program_03_BooksManagementSystem/Book_Output_2.png) |
| 4(a) | 2 | [Program 4(a): Energy Source Efficiency](#program-4a-energy-source-efficiency) | [`DemoEnergy.java`](Program_04a_EnergyEfficiency/DemoEnergy.java) | [Screenshot](Program_04a_EnergyEfficiency/Energy_Output.png) |
| 4(b) | 2 | [Program 4(b): Parking Charge System](#program-4b-parking-charge-system) | [`ParkingDemo.java`](Program_04b_ParkingCharge/ParkingDemo.java) | [Screenshot](Program_04b_ParkingCharge/Parking_Output.png) |
| 5 | 2 | [Program 5: Packages (transaction & reports)](#program-5-packages-transaction--reports) | [`transaction/Account.java`](Program_05_BankPackages/transaction/Account.java), [`reports/GenerateReport.java`](Program_05_BankPackages/reports/GenerateReport.java), [`Bank.java`](Program_05_BankPackages/Bank.java) | [Screenshot](Program_05_BankPackages/Bank_Output_Sample.png) |
| 6 | 3 | [Program 6: Railway Reservation System](#program-6-railway-reservation-system) | [`RailwayReservation.java`](Program_06_RailwayReservation/RailwayReservation.java) | [Screenshot](Program_06_RailwayReservation/RailwayReservation_Output.png) |
| 9 | 3 | [Program 9: Student Email String Operations](#program-9-student-email-string-operations) | [`StudentEmail.java`](Program_09_StringOperations/StudentEmail.java) | [Screenshot](Program_09_StringOperations/StudentEmail_Output.png) |
| 10 | 4 | [Program 10: Bus Reservation System (Multithreading)](#program-10-bus-reservation-system-multithreading) | [`Main.java`](Program_10_BusReservationMultithreading/Main.java) | [Screenshot](Program_10_BusReservationMultithreading/BusReservation_Output.png) |
| 11 | 4 | [Program 11: Online Examination Result System (Enums & Autoboxing)](#program-11-online-examination-result-system-enums--autoboxing) | [`ExamResultSystem.java`](Program_11_ExamResultSystem/ExamResultSystem.java) | [Screenshot 1](Program_11_ExamResultSystem/ExamResult_Output_1.png), [Screenshot 2](Program_11_ExamResultSystem/ExamResult_Output_2.png) |
| 12 | 5 | [Program 12: Hospital Patient Record System (Generics)](#program-12-hospital-patient-record-system-generics) | [`HospitalPatientSystem.java`](Program_12_HospitalPatientSystem/HospitalPatientSystem.java) | [Screenshot](Program_12_HospitalPatientSystem/HospitalPatient_Output.png) |
| 13(a) | 5 | [Program 13(a): Bus Route Management System (LinkedList)](#program-13a-bus-route-management-system-linkedlist) | [`BusRouteSystem.java`](Program_13a_BusRouteLinkedList/BusRouteSystem.java) | [Screenshot 1](Program_13a_BusRouteLinkedList/BusRoute_Output_1.png), [Screenshot 2](Program_13a_BusRouteLinkedList/BusRoute_Output_2.png), [Screenshot 3](Program_13a_BusRouteLinkedList/BusRoute_Output_3.png), [Screenshot 4](Program_13a_BusRouteLinkedList/BusRoute_Output_4.png) |
| 13(b) | 5 | [Program 13(b): College Placement Registration System (ArrayList & HashMap)](#program-13b-college-placement-registration-system-arraylist--hashmap) | [`PlacementRegistrationSystem.java`](Program_13b_PlacementRegistration/PlacementRegistrationSystem.java) | [Screenshot 1](Program_13b_PlacementRegistration/Placement_Output_1.png), [Screenshot 2](Program_13b_PlacementRegistration/Placement_Output_2.png), [Screenshot 3](Program_13b_PlacementRegistration/Placement_Output_3.png) |
| 1 | 1 | Practice Programs (Hello, Factorial, Fibonacci, Inheritance Practice) | [`Lab_01_PracticePrograms/`](Lab_01_PracticePrograms) | — |

---

## Program 2: Student Details

### Question

Develop a Java program to create a class `Student` with members `USN` and `Name`. Include methods to accept and display student details. Create multiple student objects and display their information.

### Java Code

**File:** [`Program_02_StudentDetails/Student.java`](Program_02_StudentDetails/Student.java)

```java
import java.util.*;
public class Student{

    String name, usn;

    public void accept(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name, usn: ");
        name = sc.nextLine();
        usn = sc.nextLine();
    }

    public void display(){
        System.out.println("Name : " + name);
        System.out.println("USN : " + usn);
    }

    public static void main(String args[]){
        Student s[] = new Student[3];
        for(int i = 0; i<3 ; i++){
            s[i] = new Student();
            s[i].accept();
        }
        for(int i = 0; i<3 ; i++){
            s[i].display();
        }
    }
}
```

### Output

![Program 2: Student Details Output](Program_02_StudentDetails/Student_Output.png)

---

## Program 3: Books Management System

### Question

Develop a Java program to create a class `Book` with members `Book ID`, `Title`, `Author`, and `Price`. Use a constructor to initialize the details. Include methods to display book information, overload `search()` to search by Book ID and Title, and create a method that accepts another `Book` object and returns the costlier book. Use a static member to maintain the total number of books created. In the main class, create multiple book objects and demonstrate all the operations.

### Java Code

**File:** [`Program_03_BooksManagementSystem/Main.java`](Program_03_BooksManagementSystem/Main.java)

```java
class Book {
    int bookID;
    String title;
    String author;
    double price;


    static int totalBooks = 0;


    Book(int id, String t, String a, double p) {
        bookID = id;
        title = t;
        author = a;
        price = p;

        totalBooks++;
    }


    void display() {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs. " + price);
        System.out.println("----------------------");
    }


    void search(int id) {
        if (bookID == id) {
            System.out.println("Book found by ID:");
            display();
        } else {
            System.out.println("Book ID not found.");
        }
    }


    void search(String t) {
        if (title.equalsIgnoreCase(t)) {
            System.out.println("Book found by Title:");
            display();
        } else {
            System.out.println("Book Title not found.");
        }
    }


    Book costlierBook(Book b) {
        if (this.price > b.price) {
            return this;
        } else {
            return b;
        }
    }
}


public class Main {
    public static void main(String[] args) {

        System.out.println("Dhruv Prakash - 1BM25CS114");


        Book b1 = new Book(101, "Java Programming",
        "James Gosling", 550);

        Book b2 = new Book(102, "Python Basics",
        "Guido van Rossum", 450);

        Book b3 = new Book(103, "Data Structures",
        "Mark Allen", 650);


        System.out.println("BOOK DETAILS");
        b1.display();
        b2.display();
        b3.display();


        System.out.println("SEARCH BY ID");
        b1.search(101);

        System.out.println("SEARCH BY TITLE");
        b2.search("Python Basics");


        System.out.println("COSTLIER BOOK");
        Book costly = b1.costlierBook(b3);
        costly.display();

        System.out.println("Total Books Created: "
        + Book.totalBooks);
    }
}
```

### Output

![Program 3: Books Management System Output (1/2)](Program_03_BooksManagementSystem/Book_Output_1.png)

![Program 3: Books Management System Output (2/2)](Program_03_BooksManagementSystem/Book_Output_2.png)

---

## Program 4(a): Energy Source Efficiency

### Question

Develop a Java program to create an abstract class `EnergySource` with members `Source ID`, `Source Name`, and `Energy Generated (in kWh)`. Include an abstract method `calculateEfficiency()`. Derive the classes `SolarEnergy` and `WindEnergy` from `EnergySource` and implement the method based on the following criteria: For `SolarEnergy`, efficiency is calculated as `(Energy Generated / 5000) × 100`. For `WindEnergy`, efficiency is calculated as `(Energy Generated / 8000) × 100`. Display source details and efficiency percentage. Demonstrate dynamic method dispatch using an `EnergySource` reference.

### Java Code

**File:** [`Program_04a_EnergyEfficiency/DemoEnergy.java`](Program_04a_EnergyEfficiency/DemoEnergy.java)

```java
abstract class EnergySource{
    int source_id;
    String source_name;
    float energy_generated;

    abstract void calc_efficiency();

    void display(){
        System.out.println("Source ID = " + source_id);
        System.out.println("Source Name = " + source_name);
        System.out.println("Energy Generated in kWh = " + energy_generated);
    }

}

public class DemoEnergy{
    public static void main(String agrs[]){
        EnergySource e1 = new SolarEnergy(123, "Hybrid", 500);
        EnergySource e2 = new WindEnergy(123, "Standard", 500);
        e1.display();
        e1.calc_efficiency();
        e2.display();
        e2.calc_efficiency();
    }
}

class SolarEnergy extends EnergySource{
    SolarEnergy(int sid, String sname, float egen){
        source_id = sid;
        source_name = sname;
        energy_generated = egen;
    }

    void calc_efficiency(){
        float eff = (energy_generated / 5000) * 100;
        System.out.println("Efficiency Percentage = " + eff);
    }
}

class WindEnergy extends EnergySource{
    WindEnergy(int sid, String sname, float egen){
        source_id = sid;
        source_name = sname;
        energy_generated = egen;
    }

    void calc_efficiency(){
        float eff = (energy_generated / 8000) * 100;
        System.out.println("Efficiency Percentage = " + eff);
    }
}
```

### Output

![Program 4(a): Energy Source Efficiency Output](Program_04a_EnergyEfficiency/Energy_Output.png)

---

## Program 4(b): Parking Charge System

### Question

Develop a Java program to create an interface `ParkingCharge` containing the methods `calculateCharge()` and `displayParkingDetails()`. Create a class `VehicleParking` with members `Vehicle Number`, `Vehicle Type`, and `Parking Hours`. Derive the classes `TwoWheeler` and `FourWheeler` from `VehicleParking` and implement the interface. Calculate the parking charge as follows: For `TwoWheeler`, charge Rs. 20 per hour for the first two hours and Rs. 10 per hour for each additional hour. For `FourWheeler`, charge Rs. 50 per hour for the first two hours and Rs. 30 per hour for each additional hour. Display vehicle details and total parking charge. Demonstrate runtime polymorphism using a `ParkingCharge` reference.

### Java Code

**File:** [`Program_04b_ParkingCharge/ParkingDemo.java`](Program_04b_ParkingCharge/ParkingDemo.java)

```java
import java.util.Scanner;


interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}


class VehicleParking {
    protected String vehicleNumber;
    protected String vehicleType;
    protected double parkingHours;

    public VehicleParking(String vehicleNumber, String vehicleType, double parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}


class TwoWheeler extends VehicleParking implements ParkingCharge {

    public TwoWheeler(String vehicleNumber, double parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20;
        } else {

            return (2 * 20) + ((parkingHours - 2) * 10);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type : " + vehicleType);
        System.out.println("Parking Hours : " + parkingHours + " hrs");
        System.out.println("Total Charge : Rs. " + calculateCharge());
        System.out.println("----------------------------------------");
    }
}


class FourWheeler extends VehicleParking implements ParkingCharge {

    public FourWheeler(String vehicleNumber, double parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50;
        } else {

            return (2 * 50) + ((parkingHours - 2) * 30);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type : " + vehicleType);
        System.out.println("Parking Hours : " + parkingHours + " hrs");
        System.out.println("Total Charge : Rs. " + calculateCharge());
        System.out.println("----------------------------------------");
    }
}


public class ParkingDemo {
    public static void main(String[] args) {

        ParkingCharge chargeRef;


        TwoWheeler bike = new TwoWheeler("KA-01-AB-1234", 4);
        FourWheeler car = new FourWheeler("KA-05-XY-9876", 3.5);

        System.out.println("=== PARKING SYSTEM DEMO (Polymorphism) ===");


        chargeRef = bike;
        chargeRef.displayParkingDetails();


        chargeRef = car;
        chargeRef.displayParkingDetails();
    }
}
```

### Output

![Program 4(b): Parking Charge System Output](Program_04b_ParkingCharge/Parking_Output.png)

---

## Program 5: Packages (transaction & reports)

### Question

Develop a Java program to create a package `transaction` containing a class `Account` with members `Account Number` and `Balance`. Include methods for deposit and withdrawal. Create another package `reports` containing a class to generate transaction reports. Import both packages into a main application.

### Java Code

**File:** [`Program_05_BankPackages/transaction/Account.java`](Program_05_BankPackages/transaction/Account.java)

```java
package transaction;

public class Account {
    public String accountNumber;
    public float balance;

    public Account(String no, float bal){
        accountNumber = no;
        balance = bal;
    }

    public void deposit(float amount){
        balance += amount;
        System.out.println("Deposited. New Balance: " + balance);
    }

    public void withdrawl(float amount){
        if(amount > balance){
            System.out.println("Amount exceeds balance.");
        }
        else{
            balance -= amount;
            System.out.println("Withdrawn. New Balance: " + balance);
        }
    }
}
```

**File:** [`Program_05_BankPackages/reports/GenerateReport.java`](Program_05_BankPackages/reports/GenerateReport.java)

```java
package reports;
import transaction.*;
public class GenerateReport {
    public void generate(Account acc){
        System.out.println("Report:");
        System.out.println("Account Number : " + acc.accountNumber);
        System.out.println("Balance : " + acc.balance);
    }
}
```

**File:** [`Program_05_BankPackages/Bank.java`](Program_05_BankPackages/Bank.java)

```java
import reports.*;
import transaction.*;
public class Bank {
    public static void main(String[] args) {
        Account acc = new Account("101", 1000.00f);
        acc.deposit(200);
        acc.withdrawl(1500);
        GenerateReport r = new GenerateReport();
        r.generate(acc);
    }
}
```

### Output

![Program 5: Packages (transaction & reports) Output](Program_05_BankPackages/Bank_Output_Sample.png)

---

## Program 6: Railway Reservation System

### Question

Develop a Java program to create a class `Reservation` in Railway Reservation Management System with methods to reserve seats. The application should:
1. Handle invalid seat numbers.
2. Handle incorrect user input.
3. Throw a custom exception `SeatAlreadyBookedException`.
4. Use multiple catch clauses.
5. Use `finally` to display transaction completion status.

### Java Code

**File:** [`Program_06_RailwayReservation/RailwayReservation.java`](Program_06_RailwayReservation/RailwayReservation.java)

```java
import java.util.*;

class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private final boolean[] seats;
    private final int totalSeats;

    public Reservation(int totalSeats) {
        this.totalSeats = totalSeats;
        this.seats = new boolean[totalSeats + 1];
    }

    public void reserveSeat(int seatNumber) throws SeatAlreadyBookedException, IllegalArgumentException {
        if (seatNumber < 1 || seatNumber > totalSeats) {
            throw new IllegalArgumentException("Invalid seat number! Please choose a seat between 1 and " + totalSeats + ".");
        }
        if (seats[seatNumber]) {
            throw new SeatAlreadyBookedException("Seat " + seatNumber + " is already booked!");
        }
        seats[seatNumber] = true;
        System.out.println("Success: Seat " + seatNumber + " has been successfully reserved.");
    }
}

public class RailwayReservation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Reservation system = new Reservation(10);
        System.out.println("Dhruv Prakash - 1BM25CS114");
        while(true){
            System.out.println("=== RAILWAY RESERVATION SYSTEM ===");
            System.out.print("Enter seat number to reserve (1-10), press 0 to exit: ");

            try {

                int seatNumber = scanner.nextInt();
                if (seatNumber == 0) break;
                system.reserveSeat(seatNumber);

            }

            catch (InputMismatchException e) {

                System.err.println("Error: Invalid input type.");
            }
            catch (IllegalArgumentException e) {

                System.err.println("Error: " + e.getMessage());
            }
            catch (SeatAlreadyBookedException e) {

                System.err.println("Error: " + e.getMessage());
            }

            finally {
                System.out.println("\n[Transaction Status]: Reservation attempt process completed.");
            }
        }
    }
}
```

### Output

![Program 6: Railway Reservation System Output](Program_06_RailwayReservation/RailwayReservation_Output.png)

---

## Program 9: Student Email String Operations

### Question

Develop a Java program to accept a student's email address and perform the following string operations:
1. Determine and display the length of the email address.
2. Extract and display the username (the part of the email address before the `@` symbol).
3. Extract and display the domain name (the part of the email address after the `@` symbol) and compare it with the valid domain `"bmsce.ac.in"` to verify whether the email belongs to the institution.
4. Convert the complete email address to lowercase and display the modified string.
5. Check whether the email address starts with a given prefix (such as a student registration number) and display an appropriate message.
6. Check whether the email address ends with the valid domain `"bmsce.ac.in"` and display the result.
7. Replace the domain `"bmsce.ac.in"` with `"cse.bmsce.ac.in"` and display the updated email address.
8. Check whether the email address contains a specific character or sequence (such as `"cse"` or `"2025"`) and display the result.
9. Remove any leading or trailing spaces in the entered email address and display the trimmed email using an appropriate string method.
10. Compare two email addresses entered by the user and display whether they are identical, ignoring case differences.

### Java Code

**File:** [`Program_09_StringOperations/StudentEmail.java`](Program_09_StringOperations/StudentEmail.java)

```java
import java.util.Scanner;

public class StudentEmail {
    public static void main(String[] args) {
        System.out.println("Dhruv Prakash - 1BM25CS114");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter email: ");
        String rawEmail = scanner.nextLine();

        String trimmedEmail = rawEmail.trim();

        System.out.println("Trimmed Email: '" + trimmedEmail + "'");

        int length = trimmedEmail.length();
        System.out.println("Length of the email: " + length);

        int atIndex = trimmedEmail.indexOf('@');
        if (atIndex > 0 && atIndex < trimmedEmail.length() - 1) {
            String username = trimmedEmail.substring(0, atIndex);
            System.out.println("Username: " + username);

            String domain = trimmedEmail.substring(atIndex + 1);
            System.out.println("Domain: " + domain);

            if (domain.equalsIgnoreCase("bmsce.ac.in")) {
                System.out.println("Verified institutional email.");
            } else {
                System.out.println("Non - institutional email");
            }
        } else {
            System.out.println("Invalid email");
        }

        String lowerCaseEmail = trimmedEmail.toLowerCase();
        System.out.println("Lowercase Email: " + lowerCaseEmail);

        System.out.print("\nEnter a prefix: ");
        String prefix = scanner.nextLine();
        if (lowerCaseEmail.startsWith(prefix.toLowerCase())) {
            System.out.println("Starts with prefix");
        } else {
            System.out.println("Does NOT start with prefix");
        }

        boolean endsWithDomain = lowerCaseEmail.endsWith("bmsce.ac.in");
        System.out.println("Ends with 'bmsce.ac.in': " + endsWithDomain);

        String updatedEmail = lowerCaseEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated Email: " + updatedEmail);

        System.out.print("\nEnter a character or sequence to search: ");
        String sequence = scanner.nextLine();
        boolean containsSeq = lowerCaseEmail.contains(sequence.toLowerCase());
        System.out.println("Contains '" + sequence + "': " + containsSeq);

        System.out.print("\nEnter a second email: ");
        String secondEmail = scanner.nextLine().trim();
        if (trimmedEmail.equalsIgnoreCase(secondEmail)) {
            System.out.println("Identical");
        } else {
            System.out.println("Not identical");
        }

        scanner.close();
    }
}
```

### Output

![Program 9: Student Email String Operations Output](Program_09_StringOperations/StudentEmail_Output.png)

---

## Program 10: Bus Reservation System (Multithreading)

### Question

Develop a Java program to simulate a Bus Reservation System where multiple customers attempt to book the same seat simultaneously. Create a class `BusReservation` to maintain seat details and demonstrate the occurrence of a race condition when synchronization is not used and how synchronization ensures safe access to the shared resource.

### Java Code

**File:** [`Program_10_BusReservationMultithreading/Main.java`](Program_10_BusReservationMultithreading/Main.java)

```java
class BusReservation {

    boolean seatAvailable = true;

    // Without synchronization
    void bookSeat(String name) {

        if (seatAvailable) {

            System.out.println(name + " is trying to book the seat");

            try {
                Thread.sleep(100);
            } catch (Exception e) {
                System.out.println(e);
            }

            seatAvailable = false;

            System.out.println(name + " successfully booked the seat");

        } else {
            System.out.println(name + " failed! Seat already booked");
        }
    }

    // With synchronization
    synchronized void bookSeatSync(String name) {

        if (seatAvailable) {

            System.out.println(name + " is trying to book the seat");

            try {
                Thread.sleep(100);
            } catch (Exception e) {
                System.out.println(e);
            }

            seatAvailable = false;

            System.out.println(name + " successfully booked the seat");

        } else {
            System.out.println(name + " failed! Seat already booked");
        }
    }
}

class User extends Thread {

    BusReservation bus;
    String userName;
    boolean sync;

    User(BusReservation bus, String name, boolean sync) {
        this.bus = bus;
        this.userName = name;
        this.sync = sync;
    }

    public void run() {

        if (sync) {
            bus.bookSeatSync(userName);
        } else {
            bus.bookSeat(userName);
        }
    }
}

public class Main {

    public static void main(String[] args) throws Exception {

        System.out.println("Dhruv Prakash - 1BM25CS114");

        BusReservation bus = new BusReservation();

        System.out.println("WITHOUT SYNCHRONIZATION");

        User u1 = new User(bus, "User 1", false);
        User u2 = new User(bus, "User 2", false);

        u1.start();
        u2.start();

        u1.join();
        u2.join();

        System.out.println("\nWITH SYNCHRONIZATION");

        bus.seatAvailable = true;

        User u3 = new User(bus, "User 3", true);
        User u4 = new User(bus, "User 4", true);

        u3.start();
        u4.start();

        u3.join();
        u4.join();
    }
}
```

### Output

![Program 10: Bus Reservation System (Multithreading) Output](Program_10_BusReservationMultithreading/BusReservation_Output.png)

---

## Program 11: Online Examination Result System (Enums & Autoboxing)

### Question

Develop a Java program to simulate an Online Examination Result System using Enumerations and Autoboxing. Create an enumeration `Result` with values `PASS`, `FAIL`, and `ABSENT`. Create a class `Student` with members `USN`, `Name`, `Marks`, and `Result Status`. Accept the marks from the user and determine the result status based on the following criteria: Marks ≥ 40 – `PASS`, Marks < 40 – `FAIL`, and Marks = -1 – `ABSENT`. Store marks using wrapper objects and demonstrate autoboxing and unboxing while calculating and displaying the result.

### Java Code

**File:** [`Program_11_ExamResultSystem/ExamResultSystem.java`](Program_11_ExamResultSystem/ExamResultSystem.java)

```java
import java.util.Scanner;

enum Result {
    PASS,
    FAIL,
    ABSENT
}


class Student {
    private String usn;
    private String name;
    private Integer marks;
    private Result resultStatus;


    public Student(String usn, String name, int rawMarks) {
        this.usn = usn;
        this.name = name;


        this.marks = rawMarks;

        this.resultStatus = evaluateResult();
    }


    private Result evaluateResult() {
        if (this.marks == -1) {
            return Result.ABSENT;
        } else if (this.marks >= 40) {
            return Result.PASS;
        } else {
            return Result.FAIL;
        }
    }


    public void displayResult() {
        System.out.println("\n--- Examination Result ---");
        System.out.println("USN : " + usn);
        System.out.println("Name : " + name);


        if (this.marks == -1) {
            System.out.println("Marks : N/A (Absent)");
        } else {
            System.out.println("Marks : " + marks);
        }

        System.out.println("Result Status : " + resultStatus);
    }
}


public class ExamResultSystem {
    public static void main(String[] args) {
        System.out.println("Dhruv Prakash - 1BM25CS114");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Student USN: ");
        String usn = scanner.nextLine();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Marks (0-100, or -1 if Absent): ");
        int inputMarks = scanner.nextInt();


        Student student = new Student(usn, name, inputMarks);


        student.displayResult();

        scanner.close();
    }
}
```

### Output

![Program 11: Online Examination Result System (Enums & Autoboxing) Output (1/2)](Program_11_ExamResultSystem/ExamResult_Output_1.png)

![Program 11: Online Examination Result System (Enums & Autoboxing) Output (2/2)](Program_11_ExamResultSystem/ExamResult_Output_2.png)

---

## Program 12: Hospital Patient Record System (Generics)

### Question

Develop a Java program to simulate a Hospital Patient Record System using Generics. Create a generic class `PatientRecord<T1, T2>` where `T1` represents the Patient ID and `T2` represents the Doctor Assigned. Include methods `addRecord(T1 patientID, T2 doctorAssigned)` to store patient details and `displayRecord()` to display the stored records. In the main method, use `BufferedReader` to accept input from the user. Demonstrate the generic class by creating a `PatientRecord<String, String>` object to store an alphanumeric Patient ID and Doctor Name, and a `PatientRecord<String, String>` object to store a numeric Patient ID entered as a string and Doctor Name. Store the entered details using the generic methods and display all patient records.

### Java Code

**File:** [`Program_12_HospitalPatientSystem/HospitalPatientSystem.java`](Program_12_HospitalPatientSystem/HospitalPatientSystem.java)

```java
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class PatientRecord<T1, T2> {
    private T1 patientID;
    private T2 doctorAssigned;

    public void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    public void displayRecord() {
        System.out.println("Patient ID : " + patientID);
        System.out.println("Doctor Assigned : " + doctorAssigned);
        System.out.println("-----------------------------------");
    }
}

public class HospitalPatientSystem {
    public static void main(String[] args) throws IOException {
        System.out.println("Dhruv Prakash - 1BM25CS114");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        PatientRecord<String, String> record1 = new PatientRecord<>();
        System.out.print("Enter Alphanumeric Patient ID: ");
        String alphaId = br.readLine();
        System.out.print("Enter Assigned Doctor Name: ");
        String doc1 = br.readLine();
        record1.addRecord(alphaId, doc1);


        PatientRecord<String, String> record2 = new PatientRecord<>();
        System.out.print("\nEnter Numeric Patient ID: ");
        String numId = br.readLine();
        System.out.print("Enter Assigned Doctor Name: ");
        String doc2 = br.readLine();
        record2.addRecord(numId, doc2);


        System.out.println("\n--- Hospital Patient Records ---");
        record1.displayRecord();
        record2.displayRecord();
    }
}
```

### Output

![Program 12: Hospital Patient Record System (Generics) Output](Program_12_HospitalPatientSystem/HospitalPatient_Output.png)

---

## Program 13(a): Bus Route Management System (LinkedList)

### Question

Develop a Java program to simulate a Bus Route Management System using a `LinkedList`. Use the `LinkedList` collection to maintain the sequence of bus stops in a route. Implement operations to add new bus stops at the beginning, end, or a specified position in the route, remove a bus stop based on the stop name or position, search for a particular bus stop, and display the complete list of bus stops in the order of the route. Display appropriate messages for successful addition, deletion, or when a specified bus stop is not found.

### Java Code

**File:** [`Program_13a_BusRouteLinkedList/BusRouteSystem.java`](Program_13a_BusRouteLinkedList/BusRouteSystem.java)

```java
import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteSystem {
    public static void main(String[] args) {
        System.out.println("Dhruv Prakash - 1BM25CS114");
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);



        while (true) {
            System.out.println("\n--- Bus Route Management System ---");
            System.out.println("1. Add Stop at Beginning");
            System.out.println("2. Add Stop at End");
            System.out.println("3. Add Stop at Specific Position");
            System.out.println("4. Remove Stop by Name");
            System.out.println("5. Remove Stop by Position");
            System.out.println("6. Search for a Bus Stop");
            System.out.println("7. Display Complete Route");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                System.out.print("Enter stop name: ");
                String firstStop = sc.nextLine();
                route.addFirst(firstStop);
                System.out.println("Added '" + firstStop + "' at the beginning of the route.");
                break;

                case 2:
                System.out.print("Enter stop name: ");
                String lastStop = sc.nextLine();
                route.addLast(lastStop);
                System.out.println("Added '" + lastStop + "' at the end of the route.");
                break;

                case 3:
                System.out.print("Enter position (0 to " + route.size() + "): ");
                int addPos = sc.nextInt();
                sc.nextLine();
                if (addPos >= 0 && addPos <= route.size()) {
                    System.out.print("Enter stop name: ");
                    String midStop = sc.nextLine();
                    route.add(addPos, midStop);
                    System.out.println("Added '" + midStop + "' at position " + addPos + ".");
                } else {
                    System.out.println("Invalid position.");
                }
                break;

                case 4:
                System.out.print("Enter stop name to remove: ");
                String remName = sc.nextLine();
                if (route.remove(remName)) {
                    System.out.println("Removed '" + remName + "' from the route.");
                } else {
                    System.out.println("Bus stop '" + remName + "' not found.");
                }
                break;

                case 5:
                System.out.print("Enter position to remove (0 to " + (route.size() - 1) + "): ");
                int remPos = sc.nextInt();
                sc.nextLine();
                if (remPos >= 0 && remPos < route.size()) {
                    String removed = route.remove(remPos);
                    System.out.println("Removed '" + removed + "' from position " + remPos + ".");
                } else {
                    System.out.println("Invalid position.");
                }
                break;

                case 6:
                System.out.print("Enter stop name to search: ");
                String searchStop = sc.nextLine();
                int index = route.indexOf(searchStop);
                if (index != -1) {
                    System.out.println("Bus stop '" + searchStop + "' found at position " + index + ".");
                } else {
                    System.out.println("Bus stop '" + searchStop + "' not found in the route.");
                }
                break;

                case 7:
                if (route.isEmpty()) {
                    System.out.println("The route has no bus stops.");
                } else {
                    System.out.println("Current Bus Route: " + String.join(" -> ", route));
                }
                break;

                case 8:
                System.out.println("Exiting Bus Route Management System.");
                sc.close();
                return;

                default:
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
```

### Output

![Program 13(a): Bus Route Management System (LinkedList) Output (1/4)](Program_13a_BusRouteLinkedList/BusRoute_Output_1.png)

![Program 13(a): Bus Route Management System (LinkedList) Output (2/4)](Program_13a_BusRouteLinkedList/BusRoute_Output_2.png)

![Program 13(a): Bus Route Management System (LinkedList) Output (3/4)](Program_13a_BusRouteLinkedList/BusRoute_Output_3.png)

![Program 13(a): Bus Route Management System (LinkedList) Output (4/4)](Program_13a_BusRouteLinkedList/BusRoute_Output_4.png)

---

## Program 13(b): College Placement Registration System (ArrayList & HashMap)

### Question

Develop a Java program to simulate a College Placement Registration System. Create a class `Student` with members `USN`, `Name`, `Branch`, and `CGPA`. Store all student records in an `ArrayList` and maintain a `HashMap` with `USN` as the key and the corresponding `Student` object as the value. Implement operations to register students, search by USN, remove records, and display all registered students using an `Iterator`.

### Java Code

**File:** [`Program_13b_PlacementRegistration/PlacementRegistrationSystem.java`](Program_13b_PlacementRegistration/PlacementRegistrationSystem.java)

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    String usn;
    String name;
    String branch;
    double cgpa;

    public Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return "USN: " + usn + " | Name: " + name + " | Branch: " + branch + " | CGPA: " + cgpa;
    }
}

public class PlacementRegistrationSystem {
    public static void main(String[] args) {
        System.out.println("Dhruv Prakash - 1BM25CS114");
        ArrayList<Student> studentList = new ArrayList<>();
        HashMap<String, Student> studentMap = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- College Placement Registration System ---");
            System.out.println("1. Register Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student Record");
            System.out.println("4. Display All Registered Students");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                System.out.print("Enter USN: ");
                String usn = sc.nextLine();

                if (studentMap.containsKey(usn)) {
                    System.out.println("Student with USN " + usn + " is already registered.");
                    break;
                }

                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Branch: ");
                String branch = sc.nextLine();
                System.out.print("Enter CGPA: ");
                double cgpa = sc.nextDouble();
                sc.nextLine();

                Student s = new Student(usn, name, branch, cgpa);
                studentList.add(s);
                studentMap.put(usn, s);
                System.out.println("Student registered successfully.");
                break;

                case 2:
                System.out.print("Enter USN to search: ");
                String searchUsn = sc.nextLine();
                Student found = studentMap.get(searchUsn);

                if (found != null) {
                    System.out.println("Record Found -> " + found);
                } else {
                    System.out.println("No student found with USN: " + searchUsn);
                }
                break;

                case 3:
                System.out.print("Enter USN to remove: ");
                String removeUsn = sc.nextLine();
                Student removed = studentMap.remove(removeUsn);

                if (removed != null) {
                    studentList.remove(removed);
                    System.out.println("Record removed for USN: " + removeUsn);
                } else {
                    System.out.println("No student found with USN: " + removeUsn);
                }
                break;

                case 4:
                if (studentList.isEmpty()) {
                    System.out.println("No students registered yet.");
                } else {
                    System.out.println("\n--- Registered Students ---");
                    Iterator<Student> itr = studentList.iterator();
                    while (itr.hasNext()) {
                        System.out.println(itr.next());
                    }
                }
                break;

                case 5:
                System.out.println("Exiting Placement Registration System.");
                sc.close();
                return;

                default:
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
```

### Output

![Program 13(b): College Placement Registration System (ArrayList & HashMap) Output (1/3)](Program_13b_PlacementRegistration/Placement_Output_1.png)

![Program 13(b): College Placement Registration System (ArrayList & HashMap) Output (2/3)](Program_13b_PlacementRegistration/Placement_Output_2.png)

![Program 13(b): College Placement Registration System (ArrayList & HashMap) Output (3/3)](Program_13b_PlacementRegistration/Placement_Output_3.png)

---
