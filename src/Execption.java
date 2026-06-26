public class findSquare{
    void square(int x)
    {
        try {
            if (x < 0) {
                throw new ArithmeticException();
            }
            int squ = x * x;
            System.out.println("the square of given number is: " + squ);
        }
        catch (ArithmeticException  E)
        {
            System.out.println("exception cought");
        }
        finally {
        System.out.println("yhis is final block");
    }
    }
}

void main(String[] args) {
findSquare find1=new findSquare();
find1.square(-2);
}