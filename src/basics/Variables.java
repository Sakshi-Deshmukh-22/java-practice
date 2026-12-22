package basics;

import java.util.Scanner;

public class Variables {
    static Scanner sc = new Scanner(System.in);
    final static double PI = 3.142;
 
    //Question1: Declare variables to store your name, age, height, profession. Print all details.
    public void personalInfo()
    {
        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Your Age: ");
        int age = sc.nextInt();
        System.out.print("Enter Your Height(in cm): ");
        int height = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Profession: ");
        String profession = sc.nextLine();
        System.out.println();
        System.out.println("------Personal Information------");
        System.out.println("Name: "+name);
        System.out.println("Age: "+age+" years");
        System.out.println("Height: "+height+" cm");
        System.out.println("Profession: "+profession);
    }
    
    //Question2: Store the marks of five subjects and calculate total marks and average.
    public void totalMarkAndAverage() {
        System.out.print("Enter Marks Of 5 Subjects: ");
        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        int s3 = sc.nextInt();
        int s4 = sc.nextInt();
        int s5 = sc.nextInt();
        int totalMarks = s1+s2+s3+s4+s5;
        double average = totalMarks/5.0;
        System.out.println();
        System.out.println("Total Marks: "+totalMarks);
        System.out.println("Average: "+average);
    }

    //Question3: Store the length and breadth of a rectangle. Calculate its area and perimeter.
    public void rectangle() {
        System.out.print("Enter Length Of Rectangle: ");
        double length = sc.nextDouble();
        System.out.print("Enter Breadth Of Rectangle: ");
        double breadth = sc.nextDouble();
        if(length<0||breadth<0)
        {
            System.out.println("Enter Valid Input.");
            return;
        }
        double area  = length*breadth;
        double perimeter = 2*(length+breadth);
        System.out.println("Area = "+area+" sq.units");
        System.out.println("Perimeter = "+perimeter+" units");
    }

    //Question4: Store the radius of a circle and calculate its area and circumference.
    public void circle() {
        System.out.print("Enter Radius Of Circle: ");
        double radius = sc.nextDouble();
        if(radius<0)
        {
            System.out.println("Enter Valid Input.");
            return;
        }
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
        System.out.println("------After Swap------");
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
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println();
        System.out.println("------After Swap------");
        System.out.println("a = "+a+"\tb = "+b);
    }

    //Question7: Calculate simple interest using principal, rate and time.
    public void simpleInterest() {
        System.out.print("Enter Principle Amount to calculate Simple Interest: ");
        double principal = sc.nextDouble();
        System.out.print("Enter Rate Of Interest: ");
        double rate = sc.nextDouble();
        System.out.print("Enter time in years: ");
        double time = sc.nextDouble();
        double simpleInterest = principal*rate*time/100;
        double totalAmount = principal + simpleInterest;
        System.out.println("Simple Interest of "+principal+" at rate of "+rate+"% per year for "+time+" years is "+simpleInterest);
        System.out.println("Total Amount is "+totalAmount);
    }

    //Question8: Convert temperature from Celsius to Fahrenheit.
    public void celsiusToFahrenheit() {
        System.out.print("Enter Temperature in Celsius: ");
        double C = sc.nextDouble();
        double F = (9*C/5)+32;
        System.out.println("Temperature in Fahrenheit: "+F);
    }

    //Question9: Convert a given number of days into years, weeks and remaining days.
    public void convertDays() {
        System.out.print("Enter Days: ");
        int days = sc.nextInt();
        if(days<0)
        {
            System.out.println("Enter Valid Input.");
            return;
        }
        int years = days/365;
        int remaining = days%365;
        int weeks = remaining/7;
        int remainingDays = remaining%7;
        System.out.println(days+" days = "+years+" years, "+weeks+" weeks, "+remainingDays+" days.");
    }

    //Question10: Demonstrate implicit and explicit type casting with suitable examples.
    public void typeCasting() {
        //implicit
        int a = 10;
        long a1 = a;
        double a2 = a;
        System.out.println("Implicit type casting:");
        System.out.println("original int a = "+a+" \nlong a1 = "+a1+" \tdouble a2 = "+a2);
        //explicit
        double b = 10.5;
        int b1 = (int) b;
        long c = 246541;
        int c1 = (int) c;
        System.out.println("Explicit type casting:");
        System.out.println("original double b = "+b+" \tint b1 = "+b1+" \noriginal long c = "+c+" \tint c1 = "+c1);
    }
}
