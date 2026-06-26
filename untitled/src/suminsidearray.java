import java.util.ArrayList;
import java.util.Scanner;

public class suminsidearray {

    //create dynamic array:
    static int[] array()
    {
        System.out.println("enter the size of array!");
        int size1=sc.nextInt();
        int arr[]=new int[size1];
        for (int i=0;i<size1;i++)
        {
            System.out.println("enter the "+i+" th index value!");
            arr[i]=sc.nextInt();

        }
        return arr;
    }

    //create method for deleting duplicates values from array:
    static void removeduplicates(int[] arr)
    {
        ArrayList<Integer> array=new ArrayList<>();
        for (int i=0;i<arr.length;i++)
        {
            for (int j=i+1;j<arr.length;j++)
            {
                if (arr[i]==arr[j])
                {
                    array.add(arr[i]);
                }
            }
            array.add(arr[i]);
        }

        for (int i:array)
        {
            System.out.println("unique values of array is: "+array.get(i));
        }
    }
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
//        System.out.println("enter the size of the array!");
//        //create array and take elements for that:
//        int size=sc.nextInt();
//        int arr[]=new int[size];
//        for (int i=0;i<size;i++)
//        {
//            System.out.println("enter the "+i+" th index value!");
//            arr[i]=sc.nextInt();
//        }
//        System.out.println("entre diserd sum value that you want to find:");
//        int sum=sc.nextInt();
//        boolean check=false;
//        for (int i=0;i<size;i++) {
//            for (int j = i + 1; j < size; j++) {
//                if (sum == (arr[i] + arr[j])) {
//                    System.out.println("the index values whos  some is exac0tly equal to desired value that are: " + i + "and" + j);
//                    check = true;
//                }
//            }
//        }
//        if (!check)
//        {
//            System.out.println("given number  sum numbers are not found:");
//        }

        //callthe array creation method:
        int[] arr1 = array();
        removeduplicates(arr1);

    }
}
