package basics;

import java.util.Scanner;

public class Operators {
    static Scanner sc = new Scanner(System.in);
    //Question1: Accept two integers and perform addition, subtraction, multiplication, division and modulus.
    public void arithmeticOperation() {
        System.out.println("Enter 2 Integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("-----Mathematics Operations-----");
        System.out.println("1. Addition: "+a+"+"+b+"="+(a+b));
        System.out.println("2. Subtraction: "+a+"-"+b+"="+(a-b));
        System.out.println("3. Multiplication: "+a+"x"+b+"="+(a*b));
        if(b!=0)
        {
            System.out.println("4. Division: "+a+"/"+b+"="+(a/b));
            System.out.println("5. Modulus: "+a+"%"+b+"="+(a%b));
        }
        else
        {
            System.out.println("Can not divide by zero.");
        }
    }

    //Question2: Accept two numbers and calculate the quotient and remainder.
    public void division() {
        System.out.println("Enter 2 Numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        if(b!=0)
        {
            System.out.println("Quotient = "+(a/b));
            System.out.println("Remainder = "+(a%b));
        }
        else
        {
            System.out.println("Can not divide by zero.");
        }
    }

    //Question3: Calculate the area of a triangle using base and height.
    public void triangleArea() {
        System.out.print("Enter Base of Triangle: ");
        double base = sc.nextDouble();
        System.out.print("Enter Height of Triangle: ");
        double height = sc.nextDouble();
        double area = height*base/2;
        System.out.println("Area = "+area+" sq.units");
    }

    //Question4: Calculate the percentage of marks obtained by a student in five subjects.
    public void percentageCalculation() {
        System.out.print("Enter Marks Of 5 Subjects: ");
        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        int s3 = sc.nextInt();
        int s4 = sc.nextInt();
        int s5 = sc.nextInt();
        int totalMarks = s1+s2+s3+s4+s5;
        double percentage = totalMarks/5.0;
        System.out.println("percentage : "+percentage+"%");
    }

    //Question5: Demonstrate all compound assignment operators (+=, -=, *=, /=, %=).
    public void assingmentOperator() {
        int a=10;
        System.out.println("initially a="+a);
        a+=10;
        System.out.println("After a+=10, a="+a);
        
        int b=20;
        System.out.println("initially b="+b);
        b-=8;
        System.out.println("After b-=8, b="+b);

        int c=6;
        System.out.println("initially c="+c);
        c*=2;
        System.out.println("After c*=2, c="+c);

        int d=50;
        System.out.println("initially d="+d);
        d/=10;
        System.out.println("After d/=10, d="+d);

        int e=15;
        System.out.println("initially e="+e);
        e%=10;
        System.out.println("After e%=10, e="+e);
    }

    //Question6: Accept two numbers and check whether the first is greater than, less than or equal to the second.
    public void compareNumbers() {
        System.out.println("Enter 2 Numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        if(a>b)
        {
            System.out.println(a+" is greator than "+b);
        }
        else if (a<b) 
        {
            System.out.println(a+" is less than "+b);
        }
        else
        {
            System.out.println("Both Are Equal");
        }
    }

    //Question7: Check whether a number is divisible by both 3 and 5.
    public void divisibleBy3And5Both() {
        System.out.println("Enter a Number: ");
        int a = sc.nextInt();
        if(a%3==0&&a%5==0)
        {
            System.out.println(a+" is divisible by both 3 and 5");
        }
        else
        {
            System.out.println(a+" is not divisible by both 3 and 5");
        }
    }

    //question8: Check whether a number is divisible by either 3 or 5, but not both.
    public void divisibleBy3Or5NotBoth() {
        System.out.println("Enter a Number: ");
        int a = sc.nextInt();
        if(a%3==0^a%5==0)
        {
            System.out.println(a+" is divisible by either 3 or 5, but not both");
        }
        else
        {
            System.out.println(a+" is either divisible by both 3 and 5, or by neither");
        }
    }

    //Question9: Check whether a given number lies between 50 and 100 (inclusive).
    public void numberBetween50To100() {
        System.out.println("Enter a Number: ");
        int a = sc.nextInt();
        if (a>=50&&a<=100) {
            System.out.println(a+" lies between 50 and 100");
        }
        else
        {
            System.out.println(a+" does not lie between 50 and 100");
        }
    }

    //Question10: Check whether a person is eligible for a student discount based on age and student status. Define your own eligibility conditions.
    public void discountEligibility() {
        /*eligibility conditions:
        1. Age: Age must be between 18 to 22
        2. Course: Course must be CSE */
        System.out.print("Enter Your Age: ");
        int age = sc.nextInt();
        if(age<=0)
        {
            System.out.println("Enter valid age");
            return;
        }
        System.out.println("Are you CSE Student(Yes/No): ");
        String answer = sc.next();
        if((age>=18&&age<=22)&&answer.equalsIgnoreCase("yes"))
        {
            System.out.println("You are eligible for student discount");
        }
        else
        {
            System.out.println("You are not eligible for student discount");
        }
    }

    //Question11: Demonstrate the difference between pre-increment and post-increment with multiple expressions.
    public void incrementOperator() {
        System.out.println("Post Increment");
        int a = 10;
        System.out.println("Initially a="+a);
        int b = a++;
        System.out.println("After b=a++\ta="+a+"\tb="+b);
        System.out.println();
        System.out.println("Pre Increment");
        int x = 10;
        System.out.println("Initially x="+x);
        int y = ++x;
        System.out.println("After y=++x\tx="+x+"\ty="+y);
        
    }

    //Question12: Find the largest of three numbers using nested ternary operators.
    public void largestOfThreeNumber() {
        System.out.println("Enter 3 Numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int largest = (a>=b&&a>=c)?a:(b>=c)?b:c;
        System.out.println("Largest Number is "+largest);
    }

    //Question13: Check whether a number is odd or even using the bitwise AND operator.
    public void evenOdd() {
        System.out.println("Enter a Number: ");
        int a = sc.nextInt();
        if((a&1)==0)
        {
            System.out.println(a+" is even");
        }
        else
        {
            System.out.println(a+" is odd");
        }
    }

    //Question14: Swap two integers using XOR without a third variable.
    public void swapUsingXOR() {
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

    //Question15: Demonstrate left shift and right shift operations with a given integer.
    public void leftRightShift() {
        System.out.print("Enter a Number: ");
        int a = sc.nextInt();
        int leftShift = a<<2;
        int rightShift = a>>2;
        System.out.println("Original a = "+a);
        System.out.println("left shift(a<<2) = "+leftShift);
        System.out.println("right shift(a>>2) = "+rightShift);
    }

    //Question16: Without using if-else, determine the maximum of two integers using the ternary operator.
    public void maximum() {
        System.out.print("Enter 2 Numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int max = (a>=b)?a:b;
        System.out.println(max+" is maximum");
    }

    //Question17: Check whether a number is a power of 2 using bitwise operators.
    public void powerOfTwo() {
        System.out.print("Enter a Number: ");
        int a = sc.nextInt();
        if(a>0&&((a&(a-1))==0))
        {
            System.out.println(a+" is a power of 2 ");
        }
        else
        {
            System.out.println(a+" is not a power of 2");
        }
    }

    //Question18: Given an integer, extract its last 4 bits using bitwise operators.
    public void extractLast4Bits() {
        System.out.print("Enter a Number: ");
        int a = sc.nextInt();
        int last4Bit = a & 15;
        System.out.println("last 4 bit of "+a+" are "+Integer.toBinaryString(last4Bit));
    }
}
