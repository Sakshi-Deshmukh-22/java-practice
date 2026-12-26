package basics;

import java.util.Scanner;

public class LoopPrograms {
    static Scanner sc = new Scanner(System.in);
    
    //Question1 :Print numbers from 1 to 100    
    //Question2 :Print numbers from 100 to 1
    //Question3 :Print numbers from 1 to n
    public void numbersPrinting() {
        for (int i = 1; i <= 100; i++) {
            System.out.print(i+"\t");
        }
        System.out.println("\n");
        for (int i = 100; i > 0; i--) {
            System.out.print(i+"\t");
        }
        System.out.println("\n");
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        if (n<=0) {
            System.out.println("Enter positive n");
            return;
        }
        for (int i = 1; i <= n; i++) {
            System.out.print(i+"\t");
        }
    }

    //Question4 :Print even numbers within a range.
    public void evenNumberPrinting() {
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        if (n<=0) {
            System.out.println("Enter positive n");
            return;
        }
        for (int i = 2; i <= n; i+=2) {
            System.out.print(i+"\t");
        }
    }

    //Question5 :Print odd numbers within a range.
    public void oddNumberPrinting() {
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        if (n<=0) {
            System.out.println("Enter positive n");
            return;
        }
        for (int i = 1; i <= n; i+=2) {
            System.out.print(i+"\t");
        }
    }

    //Question6 :Print common multiples of 3 and 5
    public void commonMultiplesOf3And5Printing() {
        System.out.print("Enter n upto you have to print common multiples of 3 and 5: ");
        int n = sc.nextInt();
        if (n<=0) {
            System.out.println("Enter positive n");
            return;
        }
        for (int i = 15; i <= n; i+=15) {
            System.out.print(i+"\t");
        }
    }

    //Question7 :Print numbers between two given limits
    public void numbersPrintingInLimits() {
        System.out.print("Enter Limit to print Numbers: ");
        int start = sc.nextInt();
        int end = sc.nextInt();
        if(start>end)
        {
            System.out.println("Enter Valid Limit");
            return;
        }
        for (int i = start; i <= end; i++) {
            System.out.print(i+"\t");
        }
    }

    //Question8 :Find the sum of numbers from 1 to n
    public void firstnNumbersSum() {
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        if (n<=0) {
            System.out.println("Enter positive n");
            return;
        }
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum+=i;
        }
        System.out.println("Sum of 1 to "+n+" is "+sum);
    }
    
    //Question9 :Find the sum of even numbers within a range
    public void evenNumberSum() {
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        if (n<=0) {
            System.out.println("Enter positive n");
            return;
        }
        int sum = 0;
        for (int i = 2; i <= n; i+=2) {
            sum+=i;
        }
        System.out.println("Sum of 1 to "+n+" even numbers is "+sum);
    }

    //Question10 :Find the sum of odd numbers within a range
    public void oddNumberSum() {
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        if (n<=0) {
            System.out.println("Enter positive n");
            return;
        }
        int sum = 0;
        for (int i = 1; i <= n; i+=2) {
            sum+=i;
        }
        System.out.println("Sum of 1 to "+n+" odd numbers is "+sum);
    }

    //Question11 :Find the sum of squares from 1 to n
    public void firstnNumberSquaresSum() {
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        if (n<=0) {
            System.out.println("Enter positive n");
            return;
        }
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum+=(long)(i*i);
        }
        System.out.println("Sum of squares of 1 to "+n+" numbers is "+sum);
    }

    //Question12 :Find the sum of cubes from 1 to n
    public void firstnNumberCubesSum() {
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        if (n<=0) {
            System.out.println("Enter positive n");
            return;
        }
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum+=(long)(i*i*i);
        }
        System.out.println("Sum of cubes of 1 to "+n+" numbers is "+sum);
    }

    //Question13 :Accept n numbers and calculate sum, average, minimum and maximum
    public void operationsOnnNumbers() {
        System.out.print("Enter how many numbers do you want to enter : ");
        int n = sc.nextInt();
        if(n<=0)
        {
            System.out.println("Enter valid number.");
            return;
        }
        int sum = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        System.out.print("Enter Numbers : ");
        for (int i = 0; i < n; i++) 
        {
            int num = sc.nextInt();
            sum += num;
            if(min>num)
            {
                min = num;
            }
            if(max<num)
            {
                max = num;
            }            
        }
        double avg = (double)sum/n;
        System.out.println("Sum = "+sum);
        System.out.println("Average = "+avg);
        System.out.println("Minimum = "+min);
        System.out.println("Maximum = "+max);
    }

    //Question14 :Skip multiples of 7 using continue.
    public void numberPrintingBySkippingMultiplesOf7() {
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        if (n<=0) {
            System.out.println("Enter positive n");
            return;
        }
        for (int i = 1; i <= n; i++) {
            if(i%7==0)
            {
                continue;
            }
            System.out.print(i+"\t");
        }
    }

    //Question15 :Stop at the first common multiple of 8 and 9 using break.
    public void numberPrintingUpto1stCommonMultipleOf8And9() {
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        if (n<=0) {
            System.out.println("Enter positive n");
            return;
        }
        for (int i = 1; i <= n; i++) {
            if(i%8==0&&i%9==0)
            {
                break;
            }
            System.out.print(i+"\t");
        }
    }

    //Question16 :Accept numbers until the user enters zero.
    public void acceptNumbersUntillZero() {
        System.out.print("Enter Numbers : ");
        while (true) {
            if(sc.nextInt()==0)
                break;
        }
    }

    //Question17 :Accept numbers until their cumulative sum exceeds 100.
    public void acceptNumbersUptoSumExceeds100() {
        int sum = 0;
        System.out.print("Enter Numbers : ");
        while (true) {
            sum +=sc.nextInt();
            if(sum>100)
                break;
        }
        System.out.println("Sum = "+sum);
    }

    //Question18 :Print a multiplication table.
    public void multiplicationTable() {
        System.out.print("Enter number to print multiplication table : ");
        int n = sc.nextInt();
        if(n<=0)
        {
            System.out.println("Enter valid positive number.");
            return;
        }
        int i = 1;
        while ((i<=10)) {
            System.out.println(n+" x "+i+" = "+(n*i));
            i++;
        }
    }

    //Question19 :Print a multiplication table up to a custom limit.
    public void multiplicationTableUptoLimit() {
        System.out.print("Enter number to print multiplication table : ");
        int n = sc.nextInt();
        System.out.print("Enter number upto to which you want to print multiplication table : ");
        int m = sc.nextInt();
        if(n<=0||m<=0)
        {
            System.out.println("Enter valid positive number.");
            return;
        }
        int i = 1;
        while ((i<=m)) {
            System.out.println(n+" x "+i+" = "+(n*i));
            i++;
        }
    } 

    //Question20 :Print multiplication tables from 1 to 10.
    public void multiplicationTable1To10() {
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 10; j++) {
                System.out.print((i*j)+"\t");
            }            
            System.out.println();
        }
    }

    //Question21 :Print all ordered pairs within given limits.
    public void printingOrderedPairs() {
        System.out.print("Enter Starting Point Of Limit : ");
        int s = sc.nextInt();
        System.out.print("Enter Ending Point Of Limit : ");
        int e = sc.nextInt();
        if(s>e) 
        {
            System.out.println("Enter Valid Limit");
            return;
        }
        System.out.println("Ordered Pairs Are : ");
        for (int i = s; i <= e; i++) {
            for (int j = s; j <= e; j++) {
                System.out.print("("+i+","+j+"), ");
            }            
            System.out.println();
        }
    }

    //Question22 :Print a rectangular grid of symbols using nested loops.
    public void rectangularGridSymbol() {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 8; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    //Question23 :Print numbers in ascending order using while.
    public void numberPrintingWithWhileLoop() {
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        if (n<=0) {
            System.out.println("Enter positive n");
            return;
        }
        int i = 1;
        while (i<=n) {
            System.out.print(i+"\t");
            i++;
        }
    }

    //Question24 :Keep accepting input until a positive number is entered.
    public void acceptNumbersUntillPositive() {
        System.out.print("Enter Numbers : ");
        while (true) {
            if(sc.nextInt()>0)
                break;
        }
    }

    //question25 :Create a menu-driven calculator using do-while.
    public void calculator() {
        int op=0;
		do {
            System.out.print("\n1. Addition\n2. Subtraction\n3. Multiplication\n4. Division\n5. Exit\nChoose Option: ");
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
		}while(op!=5);
    }
}
