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
            System.out.println(n+" is not divisible by both 5 but not 11");
        }
        else if(n%11==0)
        {
            System.out.println(n+" is not divisible by both 11 but not 5");
        }
        else 
        {
            System.out.println(n+" is not divisible by neither 5 nor 11");
        }
    }

    //Question9 :Check whether a three-digit number is an Armstrong number.
    public void threeDigitNumberArmstrongOrNot() {
        System.out.print("Enter a Three Digit Positive Number: ");
        int n = sc.nextInt();
        if(n<=0||(n<100||n>999))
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
}
