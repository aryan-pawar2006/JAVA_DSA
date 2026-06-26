import com.sun.nio.sctp.Association;
import com.sun.nio.sctp.SendFailedNotification;

interface SendNotification{
    void send();
        }

    public class Emailnotification implements SendNotification{

            @Override
            public void send()
            {
                System.out.println("email is successfully send to user!");
            }
        }

        //create another interface :
interface PaymentService{
      void payment();

        }

public class CardPayment implements PaymentService{
    @Override
    public void payment() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter amount you want to pay!");
        int amount=sc.nextInt();
        if (amount>0 && amount<20000)
        {
            System.out.println("your amount successfuly get paiyed ");
        }
        else
        {
            System.out.println("balance either less than zero or greter than 20,000");
        }
        System.out.println("This is card Payment Method !");
    }
}

//create one final method and try to overide it:
//public class NameMethod{
//    final void showname()
//    {
//
//    }
//}
//public class AryanName extends NameMethod{
//    void showname()
//    {
//
//    }
//}
//that meance after declaring any method or object as final it cant be override
void main(String[] args) {
Emailnotification notification1=new Emailnotification();
notification1.send();
CardPayment payment1=new CardPayment();
payment1.payment();
}