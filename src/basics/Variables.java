package basics;

import java.util.*;

public class Variables {
    static Scanner sc = new Scanner(System.in);
    final static double PI = 3.142;
 
    //Question1: Declare variables to store your name, age, height, profession. Print all details.
    public void personalInfo()
    {
        System.out.print("Enter Your Name: ");
        String Name = sc.nextLine();
        System.out.print("Enter Your Age: ");
        int Age = sc.nextInt();
        System.out.print("Enter Your Height(in cm): ");
        int Height = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Profession: ");
        String Profession = sc.nextLine();
        System.out.println();
        System.out.println("------Personal Information------");
        System.out.println("Name: "+Name);
        System.out.println("Age: "+Age+" Kg");
        System.out.println("Height: "+Height+" cm");
        System.out.println("Profession: "+Profession);
    }
    
    //Question2: Store the marks of five subjects and calculate total marks and average.
    public void totalMarkAndAverage() {
        System.out.print("Enter Marks Of 5 Subjects: ");
        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        int s3 = sc.nextInt();
        int s4 = sc.nextInt();
        int s5 = sc.nextInt();
        int TotalMarks = s1+s2+s3+s4+s5;
        double Average = TotalMarks/5.0;
        System.out.println();
        System.out.println("Total Marks: "+TotalMarks);
        System.out.println("Average: "+Average);
    }

    //Question3: Store the length and breadth of a rectangle. Calculate its area and perimeter.
    public void rectangle() {
        System.out.print("Enter Length Of Rectangle: ");
        int length = sc.nextInt();
        System.out.print("Enter Breadth Of Rectangle: ");
        int breadth = sc.nextInt();
        int area  = length*breadth;
        int perimeter = 2*(length+breadth);
        System.out.println("Area = "+area+" sq.units");
        System.out.println("Perimeter = "+perimeter+" units");
    }

    //Question4: Store the radius of a circle and calculate its area and circumference.
    public void circle() {
        System.out.print("Enter Radius Of Circle: ");
        double radius = sc.nextDouble();
        double area = PI*radius*radius;
        double circumference = 2*PI*radius;
        System.out.println("area = "+area+" sq.units");
        System.out.println("circumference = "+circumference+" units");
    }

    //Question5: Swap two numbers using a third variable.
    public void swapWithThirdVariable() {
        System.out.print("Enter Two Numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println();
        System.out.println("------Before Swap------");
        System.out.println("a = "+a+"\tb = "+b);
        int c = a;
        a=b;
        b=c;
        System.out.println();
        System.out.println("------Before Swap------");
        System.out.println("a = "+a+"\tb = "+b);
        }

    //Question6: Swap two numbers without using a third variable.
    public void swapWithoutThirdVariable() {
        System.out.print("Enter Two Numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println();
        System.out.println("------Before Swap------");
        System.out.println("a = "+a+"\tb = "+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println();
        System.out.println("------Before Swap------");
        System.out.println("a = "+a+"\tb = "+b);
    }

    //Question7: Calculate simple interest using principal, rate and time.
    public void simpleInterest() {
        System.out.print("Enter Principle Amount to calculate Simple Interest: ");
        double P = sc.nextDouble();
        System.out.print("Enter Rate Of Interest: ");
        double R = sc.nextDouble();
        System.out.print("Enter time in years: ");
        double T = sc.nextDouble();
        double SI = P*R*T/100;
        double TotalAmount = P+SI;
        System.out.println("Simple Interest of "+P+" at rate of "+R+"% per year for "+T+" years is "+SI);
        System.out.println("Total Amount is "+TotalAmount);
    }

    //Question8: Convert temperature from Celsius to Fahrenheit.
    public void CelsiusToFahrenheit() {
        System.out.print("Enter Temperature in Celsius: ");
        double C = sc.nextDouble();
        double F = (9*C/5)+32;
        System.out.println("Temperature in Fahrenheit: "+F);
    }

    //Question9: Convert a given number of days into years, weeks and remaining days.
    public void convertDays() {
        System.out.print("Enter Days: ");
        int days = sc.nextInt();
        int years = days/365;
        int remaining = days%365;
        int weeks = remaining/7;
        int RemainingDays = remaining%7;
        System.out.println(days+" days = "+years+" years, "+weeks+" weeks, "+RemainingDays+" days.");
    }
}
