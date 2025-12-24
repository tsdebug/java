// WAR a java program to get the largest of 3 Numbers

import java.util.Scanner;

class Largest{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("First number:");
        int a = sc.nextInt();
        System.out.print("Second number:");
        int b = sc.nextInt();
        System.out.print("Third number:");
        int c = sc.nextInt();
        int largest;
        if(a>=b && a>=c){
            largest = a;
        }
        else if(b>=a && b>=c){
            largest = b;
        }
        else{
            largest = c;
        }
        System.out.println("The largest number is:"+largest);
    }
}