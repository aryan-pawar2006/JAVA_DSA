import java.util.ArrayList;
import java.util.Scanner;

public class rotatearaybykposition {
    //create method to swap:
    static void swap(int[] arr,int i,int j)
    {
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }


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

    //for totating the array:
    static void rotatearray(int[] arr,int position)
    {
            int[] arr1 = new int[arr.length];
            for (int i = 0; i < arr.length; i++) {
                int newidx = (i - position + arr.length) % arr.length;
                arr1[newidx] = arr[i];
            }
            for (int j = 0; j < arr.length; j++) {
                arr[j] = arr1[j];

        }
        System.out.println("after rotating the position : ");
        for (int i=0;i< arr.length;i++)
        {
            System.out.println(i+" th index value of array is: "+arr[i]);
        }
    }



    //with the help of arraylist rotate with position:
    static void Rotate(ArrayList<Integer> arr,int k)
    {
        for (int i=0;i<k;i++)
        {
            int first=arr.remove(0);
            arr.add(first);
        }

        for (int i=0;i<arr.size();i++)
        {
            System.out.print(arr.get(i)+"\t");
        }
    }

    static ArrayList<Integer> arrayList()
    {
        ArrayList<Integer> arrayList1=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("enter how many element that you want to add in array!");
        int size=sc.nextInt();
        for (int i=0;i<size;i++) {
            System.out.println("enter any value for array!");
            int value = sc.nextInt();
            arrayList1.add(value);
        }
        return arrayList1;
    }

    static void main(String[] args) {
        int[] array=array();
        rotatearray(array,2);

        ArrayList<Integer> arrayList=arrayList();
        Rotate(arrayList,2);
    }
}
