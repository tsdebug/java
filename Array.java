import java.util.Scanner;

class Array{
    public static void main(String args[]){
        int i;
        int arr[] = new int [5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array elements");
        for(i=0; i<5; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Array elements are: ");
        for(i=0; i<5; i++){
            System.out.print(arr[i]+" ");
        }
    }
 }