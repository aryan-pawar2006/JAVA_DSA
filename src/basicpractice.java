
public class PrintName{
    void print() {
        System.out.println("this is aryan pawar");
    }
}

    void find_max()
    {
        Scanner sc=new Scanner(System.in);
        int[] arra={2,4,3};
        //find the max n given array:
        int max=arra[0];
        for (int i=1;i< arra.length;i++)
        {
            if (arra[i]>max)
            {
                max=arra[i];
            }
        }
        System.out.println("max element from the given array: "+max);
    }

    //find the even and odd number from the given umbers:
public  void evenodd()
{
    int n;
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the number that you want to takein problem:");
    n=sc.nextInt();

    //for the second argest:
    int[] arra1=new int[n];
    int largest=0;
    int seclargest=0;
    for (int i=0;i<n;i++)
    {
        System.out.println("enter the "+i+" element of array");
        arra1[i]=sc.nextInt();

            if (arra1[i] >largest) {
                seclargest = largest;
                largest = arra1[i];
            }

//        if (i==0 ||i==1)
//        {
//            largest=arra1[0];
//            seclargest=arra1[1];
//        }
//        else
//        {
//            if (largest<seclargest)
//            {
//
//            }
//        }


    }
    List<Integer> even=new ArrayList<>();
    List<Integer> odd=new ArrayList<>();

    System.out.println("largest ele from array: "+largest);
    System.out.println("seclargest ele from array: "+seclargest);

    int evencount=0;
    int oddcount=0;
    //find the ven and odd:
    for (int i=0;i< n;i++)
    {
        if (arra1[i]%2==0)
        {
            even.add(arra1[i]);
//            even[evencount]=arra1[i];
//            evencount++;
        }
        else
        {

            odd.add(arra1[i]);
//            odd[oddcount]=arra1[i];
//            oddcount++;
        }

    }
    System.out.println("count of even numbers from the given array is:"+even.size());
    System.out.println("count of odd numbers from the given array is:"+odd.size());
//    for (int i=0;i< even.length;i++)
//    {
//        System.out.println("ith even ele"+even[i]);
//    }
//
//    for (int i=0;i< odd.length;i++)
//    {
//        System.out.println("ith odd ele"+odd[i]);
//    }

}

void main(String[] args) {
PrintName name1 = new PrintName();
name1.print();
find_max();
//for finding the ven and odd
evenodd();

}