import java.util.Scanner;

public class insertwithshift {
    static int[] arr =new int[4];
    static Scanner sc=new Scanner(System.in);

    //inserting with shift  value:
    static void insertwithshift(int value, int idx)
    {
        for (int i=4-1;i>idx;i--)
        {
            arr[i]=arr[i-1];
        }
        arr[idx]=value;

    }
    static void main() {

        for(int i=0;i<4;i++)
        {
            System.out.println("enter the "+i+" th idex value!");
            arr[i]=sc.nextInt();
        }


        System.out.println("enter the elemnet that you want to insert:");
        int ele=sc.nextInt();
        System.out.println("enter index where you want to insert value(1-3):");
        int value=sc.nextInt();

        insertwithshift(ele,value);
        for (int i=0;i<4;i++)
        {
            System.out.println("arra value at "+i+" th index is: "+arr[i]);
        }

        System.out.println("enter idx value where from where you want to delete your element!");
        int idx=sc.nextInt();
        deletewithshift(idx );
        System.out.println("after the deletion operation :");
        for (int i=0;i<4;i++)
        {
            System.out.println("arra value at "+i+" th index is: "+arr[i]);
        }
    }

    //now create method tp delete element by shift:
    static void deletewithshift(int idx)
    {
        for (int i=idx+1;i<4;i++)
        {
            arr[i-1]=arr[i];
        }
        arr[4-1]=0;
    }

}
