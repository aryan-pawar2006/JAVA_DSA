import java.util.Scanner;

public class arraysoartcheck {

    static void main(String[] args) {
        //take any array;
        int arr1[]=new int[5];
        Scanner sc=new Scanner(System.in);
        System.out.println("  enter the five number  for inputes of array:");
        for (int i=0;i<5;i++)
        {
            System.out.println("enter the "+(i+1)+" th number of array");
            arr1[i]=sc.nextInt();
        }

        //for finding is it sorted or not:
        int temp=arr1[0];
        int check=0;
        for (int i=1;i<5;i++)
        {
            if (arr1[i]>temp)
            {
                System.out.println();
                temp=arr1[i];
                check=i;

            }
            else
            {
                System.out.println("given array is not sorted !");
                break;
            }
        }
        if (check==4)
        {
            System.out.println("given array is sorted!");
        }
    }
}
