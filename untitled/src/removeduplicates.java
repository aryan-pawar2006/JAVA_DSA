import java.util.ArrayList;
import java.util.Scanner;

public class removeduplicates{

    //for creation of new array:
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


    //for reversing the array:
    static void reversearray(int[] arr)
    {
        for (int i=0,j= arr.length-1;i<j;i++,j--)
        {
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }

        System.out.println("the array after reverse operation: ");
        for (int i=0;i< arr.length;i++)
        {
            if (i==0)
            {
                System.out.print("[\t");
            }
            System.out.print(arr[i]+"\t");
            if (i== arr.length-1) {
            System.out.print("]");
        }
        }
    }

    //find the missing number from array:
    static void findmessingnumber(int[] arr)
    {
        int smalest=0;
        int largest=0;
        for (int i=0;i< arr.length;i++) {
            if (i == 0) {
                smalest = arr[0];
                largest = arr[1];
            }
            else if (i > 0) {

            if (arr[i] < smalest) {
                smalest = arr[i];
            } else if (arr[i]>largest){
                largest = arr[i];
            }
        }
        }
        for (int i=1;i<=largest;i++)
        {
            boolean ispresent=false;
            for (int j=0;j< arr.length;j++)
            {
                if (i==arr[j])
                {
                    ispresent=true;
                    break;
                }
                else
                {
                    ispresent=false;
                }
            }
            if (!ispresent) {
                System.out.println("the messing element value is: " + i);
            }
        }
    }

    //chevk the pair sum:
   static void pairsum(int[] arr,int target)
    {
        for (int i=0;i< arr.length;i++)
        {
            for (int j=i+1;j< arr.length;j++)
            {
                if ((arr[i]+arr[j])==target)
                {
                    System.out.println("pair is found and their index value is: "+i+"and"+j);
                }
            }
        }
    }
    //create method to check given array is sorted or not:
   static void checksorted(int[] arr)
    {
        boolean check=true;
        for (int i=0;i< arr.length-1;i++)
        {
            if (arr[i]>arr[i+1])
            {
                check=false;
            }
        }
        if (check)
        {
            System.out.println("given array is sorted!");
        }
        else
        {
            System.out.println("given array is not sorted!");
        }
    }
    //for removing duplicate from array :
    static void removeduplicate(int[] arr)
    {
        ArrayList<Integer> arrlist=new ArrayList<>();
        boolean check=false;
        for (int i=0;i<arr.length;i++)
        {
            for (int j=0;j<arrlist.size();j++)
            {
                if (arr[i]==arrlist.get(j))
                {
                    check=true;
                    break;
                }
            }
            if (!check)
            {
                arrlist.add(arr[i]);
            }
        }

        System.out.println("array after removing duplicates: ");
        for (int i:arrlist)
        {
            System.out.print(i+"\t");
        }
    }
    public static void main() {
        int[] arr1=array();
//        removeduplicate(arr1);

//       checksorted(arr1);
//       reversearray(arr1);
       findmessingnumber(arr1);
       //for finding the pair of sum:
        pairsum(arr1,4);
    }
}