import java.util.Scanner;

public class FindMajority {

    //for creating the array:
    static int[] array()
    {
        System.out.println("enter the size of  the array!");
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr1=new int[size];
        for (int i=0;i<arr1.length;i++)
        {
            System.out.println("enter the "+i+" th element of array");
            arr1[i]= sc.nextInt();
        }
        return arr1;
    }

    //now for finding the majority element::
    static void majority(int[] arr){
        boolean check=false;
        for (int i=0;i<arr.length;i++)
        {
            int count=1;

            for (int j=i+1;j<arr.length;j++)
            {
                if (arr[i]==arr[j])
                {
                    count++;
                }
            }
            if (count>((arr.length)/2))
            {
                System.out.println("the majority element is present :"+arr[i]);
                check=true;
                break;
            }
        }
        if (!check)
        {
            System.out.println("majority element is not present !");
        }
    }

    static void main(String[] args) {
        int[] arra1=array();
        majority(arra1);
    }
}
