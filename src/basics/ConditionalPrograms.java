package basics;

import java.util.Scanner;

public class ConditionalPrograms {
    static Scanner sc = new Scanner(System.in);

    //Question1 :Check whether a number is positive, negative or zero.
    public void numCheck() {
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();
        if (n>0) 
        {
            System.out.println("Number is Positive");
        } 
        else if (n<0) 
        {
            System.out.println("Number is Negative");
        } 
        else 
        {
            System.out.println("Number is Zero");
        }
    }

    //Question2 :Check whether a number is even or odd.
    public void evenOdd() {
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();
        if (n%2==0) {
            System.out.println("Number is Even");
        } else {
            System.out.println("Number is Odd");
        }
    }
    
    //Question3 :Find the largest among three numbers.
    public void largestAmongThreeNumbers() {
        System.out.print("Enter 3 Numbers: ");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();
        if(n1>=n2&&n1>=n3)
        {
            System.out.println(n1+" is largest.");
        }
        else if (n2>=n3) {
            System.out.println(n2+" is largest");
        }
        else 
        {
            System.out.println(n3+" is largest");
        }
    }
    
    //Question4 :Find the smallest among three numbers.
    public void smallestAmongThreeNumbers() {
        System.out.print("Enter 3 Numbers: ");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();
        if(n1<=n2&&n1<=n3)
        {
            System.out.println(n1+" is smallest.");
        }
        else if (n2<=n3) {
            System.out.println(n2+" is smallest");
        }
        else 
        {
            System.out.println(n3+" is smallest");
        }
    }
    
    //Question5 :Check whether a given year is a leap year.
    public void leapYearCheck() {
        System.out.print("Enter Year: ");
        int year = sc.nextInt();
        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println(year+" is Leap Year.");
        } else {
            System.out.println(year+" is Not Leap Year.");
        }
    }

    //Question6 :Check whether a character is a vowel or consonant.
    public void vowelOrConsonant() {
        System.out.print("Enter Any letter in English Alphabet: ");
        char ch = sc.next().charAt(0);
        if((ch>=65&&ch<=90)||(ch>=97&&ch<=122))
        {
            if(ch=='a'||ch=='A'||ch=='E'||ch=='e'||ch=='i'||ch=='I'||ch=='o'||ch=='O'||ch=='u'||ch=='U')
            {
                System.out.println(ch+" is vowel.");
            }
            else
            {
                System.out.println(ch+" is consonant.");
            }
        }
        else
        {
            System.out.println("Enter Letter from English Alphabet Only.");
        }
    }

    //Question7 :Check whether a character is uppercase, lowercase, a digit or a special character.
    public void charType() {
        System.out.print("Enter Any letter in English Alphabet: ");
        char ch = sc.next().charAt(0);
        if(ch>=65&&ch<=90)
        {
            System.out.println(ch+" is Uppercase Character");
        }
        else if((ch>=97&&ch<=122))
        {
            System.out.println(ch+" is lowercase Character");
        }
        else if(ch>=48&&ch<=57)
        {
            System.out.println(ch+" is Digit");
        }
        else 
        {
            System.out.println(ch+" is Special Character");
        }
    }

    //Question8 :Check whether a number is divisible by 5, 11, both or neither.
    public void numberDivisibleBy5Or11() {
        System.out.println("Enter a Number: ");
        int n = sc.nextInt();
        if(n%5==0&&n%11==0)
        {
            System.out.println(n+" is divisible by both 5 and 11");
        }
        else if(n%5==0)
        {
            System.out.println(n+" is divisible by 5 but not 11");
        }
        else if(n%11==0)
        {
            System.out.println(n+" is divisible by 11 but not 5");
        }
        else 
        {
            System.out.println(n+" is divisible by neither 5 nor 11");
        }
    }

    //Question9 :Check whether a three-digit number is an Armstrong number.
    public void threeDigitNumberArmstrongOrNot() {
        System.out.print("Enter a Three Digit Positive Number: ");
        int n = sc.nextInt();
        if(n<100||n>999)
        {
            System.out.println("Enter Valid 3 Digit Positive Number");
            return;
        }
        int temp=n;
        int sum=0;
        while (temp>0) {
            int rem=temp%10;
            sum=sum+rem*rem*rem;
            temp=temp/10;
        }
        if(n==sum)
            System.out.println(n+" Armstrong Number.");
        else
            System.out.println(n+" is Not Armstrong");
    }

    /*Question10 :Calculate grades based on marks:
                Marks Grade
                90–100 A
                80–89  B
                70–79  C
                60–69  D
                Below 60 F
                Reject invalid marks outside 0–100.*/
    public void gradeCalculate() {
        System.out.print("Enter Marks to Calculate Grade: ");
        int m = sc.nextInt();
        if(!(m>=0&&m<=100))
        {
            System.out.println("Enter valid marks between 0 to 100 only.");
            return;
        }
        else if(m>=90)
        {
            System.out.println("Grade : A");
        }
        else if (m>=80&&m<=89) 
        {
            System.out.println("Grade : B");            
        }
        else if (m>=70&&m<=79) 
        {
            System.out.println("Grade : C");            
        }
        else if (m>=60&&m<=69) 
        {
            System.out.println("Grade : D");            
        }
        else
        {
            System.out.println("Grade : F");            
        }
    }

    //Question11 :Check voting eligibility based on age.
    public void votingEligibility() {
        System.out.print("Enter Your Age: ");
        int age = sc.nextInt();
        if(age<=0||age>100)
        {
            System.out.println("Enter Valid Age");
            return;
        }
        else if(age>=18)
        {
            System.out.println("You Are Eligible For Voting");
        }
        else
        {
            System.out.println("You Are Not Eligible For Votiing");
        }
    }
    
    /*Question12 :Calculate an electricity bill using these slabs (your chosen assumptions):
                    First 100 units: ₹2/unit
                    Next 100 units: ₹3/unit
                    Above 200 units: ₹5/unit*/
    public void electricityBill() {
        System.out.print("Enter Unit Consumed: ");
        int units = sc.nextInt();
        int bill;
        if(units<0)
        {
            System.out.println("Enter Valid Input");
            return;
        }
        if(units<=100)
        {
            bill = 2*units;
        }
        else if(units>100&&units<=200)
        {
            bill = 2*100+3*(units-100);
        }
        else 
        {
            bill = 2*100+3*100+5*(units-200);
        }
        System.out.println("Electricity bill is Rs. "+bill);
    }
    
    //Question13 :Check whether three given sides form a valid triangle.
    public void isTriangle() {
        System.out.println("Enter Lengths Of sides To Check Whether These Sides Form A Valid Triangle: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if (a<=0||b<=0||c<=0) {
            System.out.println("Enter Valid Lengths Of Triangle");
            return;
        }
        if (!((a+b<=c)||(a+c<=b)||(b+c<=a))) {
            System.out.println("These Sides Form A Valid Triangle.");
        } else {
            System.out.println("These Sides Does Not form A Valid Triangle.");
        }
    }
    
    //Question14 :Determine whether a valid triangle is equilateral, isosceles or scalene.
    public void triangleType() {
        System.out.println("Enter Lengths Of Sides Of Triangle: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if (a<=0||b<=0||c<=0) {
            System.out.println("Enter Valid Lengths Of Triangle");
            return;
        }
        if((a+b<=c)||(a+c<=b)||(b+c<=a))
        {
            System.out.println("These Sides Does Not form A Valid Triangle.");
            return;
        }
        else if((a==b)&&(a==c))
        {
            System.out.println("Triangle is Equilateral.");
        }
        else if((a!=b)&&(b!=c)&&(a!=c))
        {
            System.out.println("Triangle is Scalene.");
        }
        else
        {
            System.out.println("Triangle is Isosceles.");
        }
    }
    
    //Question15 :Create a simple calculator using switch.
    public void simpleCalculator() {
        
		int op=0;
		while(op!=5) {
            System.out.print("\n1. Addition\n2. Subtraction\n3. Multiplicatin\n4. Division\n5. Exit\nChoose Option: ");
			op=sc.nextInt();
            if (op==5) {
                System.out.println("Exit From Loop\n");
                break;
            }
            if(op<1||op>5)
            {
                System.out.println("Enter Valid Choice");
                continue;
            }
			System.out.print("Enter two numbers: ");
			double a=sc.nextDouble();
			double b=sc.nextDouble();
			switch(op)
			{
				case 1: 
					System.out.println(a+"+"+b+"="+(a+b)+"\n");
					break;
				case 2: 
					System.out.println(a+"-"+b+"="+(a-b)+"\n");
					break;
				case 3: 
					System.out.println(a+"*"+b+"="+a*b+"\n");
					break;
				case 4: 
                    if(b!=0)
                    {
					    System.out.println(a+"/"+b+"="+a/b+"\n");
                    }
                    else
                    {
                        System.out.println("Can not divide by zero.\n");
                    }
					break;
			}
		}
    }
    
    //Question16 :Accept a month number and display the month name.
    public void monthName() {
        System.out.print("Enter Month Number: ");
        int month = sc.nextInt();
        switch(month)
			{
				case 1: 
					System.out.println("Month : January");
					break;
				case 2: 
					System.out.println("Month : February");
					break;
				case 3: 
					System.out.println("Month : March");
					break;
				case 4: 
                    System.out.println("Month : April");
					break;
				case 5: 
					System.out.println("Month : May");
					break;
                case 6: 
					System.out.println("Month : June");
					break;
				case 7: 
					System.out.println("Month : July");
					break;
				case 8: 
                    System.out.println("Month : August");
					break;
				case 9: 
					System.out.println("Month : September");
					break;
                case 10: 
					System.out.println("Month : October");
					break;
				case 11: 
					System.out.println("Month : November");
					break;
                case 12: 
					System.out.println("Month : December");
					break;
				default: 
					System.out.println("Enter Valid Month Number");
			}
    }
    
    //Question17 :Accept a month number and year, then display the number of days in that month.
    public void monthDays() {
        System.out.print("Enter Month Number: ");
        int month = sc.nextInt();
        if((month<1||month>12))
        {
            System.out.println("Enter Valid Month Number");
            return;
        }
        System.out.print("Enter Year: ");
        int year = sc.nextInt();
        if(year<=0)
        {
            System.out.println("Enter Valid Year");
            return;
        }
        boolean leap = false;
        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0))
        {
            leap = true;
        }
        int days;
        if((month%2!=0&&month<8)||(month%2==0&&month>7))
        {
            days = 31;
        }
        else if(month==2)
        {
            if(leap)
            {
                days = 29;
            }
            else
            {
                days = 28;
            }
        }
        else 
        {
            days = 30;
        }
        switch(month)
			{
				case 1: 
					System.out.println("Month : January");
					break;
				case 2: 
					System.out.println("Month : February");
					break;
				case 3: 
					System.out.println("Month : March");
					break;
				case 4: 
                    System.out.println("Month : April");
					break;
				case 5: 
					System.out.println("Month : May");
					break;
                case 6: 
					System.out.println("Month : June");
					break;
				case 7: 
					System.out.println("Month : July");
					break;
				case 8: 
                    System.out.println("Month : August");
					break;
				case 9: 
					System.out.println("Month : September");
					break;
                case 10: 
					System.out.println("Month : October");
					break;
				case 11: 
					System.out.println("Month : November");
					break;
                case 12: 
					System.out.println("Month : December");
					break; 
			}
        System.out.println("Days : "+days);
    }
    
    //Question18 :Create a menu-driven program to calculate the area of a circle, rectangle or triangle.
    public void area() {
        int ch = 0;
        do {
            System.out.println("-----Menu-----");
            System.out.println("1. To Find Area Of Circle");
            System.out.println("2. To Find Area Of Rectangle");
            System.out.println("3. To Find Area Of Triangle");
            System.out.println("4. Exit");
            System.out.print("Choose Option: ");
            ch = sc.nextInt();
            
                        switch (ch) {
                            case 1:
                              System.out.println();
                              System.out.print("Enter Radius of circle: ");
                              double radius = sc.nextDouble();
                              if(radius<0)
                              {
                                System.out.println("Enter Valid Radius");
                                continue;
                              }
                              double areaCircle = 3.142*radius*radius;
                              System.out.println("Area of Circle is "+areaCircle+" sq.units");
                              break;

                            case 2:
                              System.out.println();
                              System.out.print("Enter Length of Rectangle: ");
                              double length = sc.nextDouble();
                              if(length<0)
                              {
                                System.out.println("Enter Valid Length");
                                continue;
                              }
                              System.out.print("Enter Breadth of Rectangle: ");
                              double breadth = sc.nextDouble();
                              if(breadth<0)
                              {
                                System.out.println("Enter Valid Breadth");
                                continue;
                              }
                              double areaRectangle = length*breadth;
                              System.out.println("Area of Rectangle is "+areaRectangle+" sq.units");
                              break;

                            case 3:
                              System.out.println();
                              System.out.print("Enter Base of Triangle: ");
                              double base = sc.nextDouble();
                              if(base<0)
                              {
                                System.out.println("Enter Valid Base");
                                continue;
                              }
                              System.out.print("Enter Height of Triangle: ");
                              double height = sc.nextDouble();
                              if(height<0)
                              {
                                System.out.println("Enter Valid Height");
                                continue;
                              }
                              double areaTriangle = height*base/2;
                              System.out.println("Area of Triangle is "+areaTriangle+" sq.units");
                              break;

                            case 4:
                              System.out.println("Exit Program.");
                              break;
            
                            default:
                              System.out.println("Enter Valid Choice!");
                              break;
                        }
        }while (ch!=4);
    }
    
    //Question19 :Create a program to calculate income tax using tax slabs that you define and clearly document.
    public void incomeTax() {
        /*Income            Tax
          Up to 300000       0%
          300001 to 600000   5%
          600001 to 900000   10%
          Above 900000       15%*/
        System.out.print("Enter Annual Income: ");
        double income = sc.nextDouble();
        double tax;
        if(income<0)
        {
            System.out.println("Enter Valid Income");
            return;
        }
        if(income<=300000)
        {
            tax = 0;
        }
        else if(income>300000&&income<=600000)
        {
            tax = 5*(income-300000)/100;
        }
        else if(income>600000&&income<=900000)
        {
            tax = (5*300000/100)+(10*(income-600000)/100);
        }
        else 
        {
            tax = (5*300000/100)+(10*300000/100)+(15*(income-900000)/100);
        }
        System.out.println("Income tax is Rs. "+tax);
    }
}
