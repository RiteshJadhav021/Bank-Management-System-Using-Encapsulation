import bank.Bank;


import java.util.Scanner;

public class User {
    public static void main(String[] args) {
        Bank u1=new Bank("Ritesh",1234,1010,4500);
        Bank u2=new Bank("Rushi",2020,4444,5000);

        Bank[] accounts = {u1, u2};

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Account Number:");
        int accNo = sc.nextInt();

        Bank currentUser = null;

        for(Bank acc : accounts){
            if(acc.getAccountNo() == accNo){
                currentUser = acc;
                break;
            }

        }
        if(currentUser==null){
            System.out.println("Invalid user");
            return;
        }


        while(true){
            System.out.println("Do you want to continue Trascation if Yes enter : y else n");
            String ch=sc.next();
            if(ch.equals("y")) {


                System.out.println(" 1 : check balance \n 2 :withdraw money \n 3 : Deposit Money \n 4 : Account Details \n 5 : exit");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:

                        System.out.println("Enter the pin ....");
                        int newPin = sc.nextInt();

                        if (currentUser.getPin() == newPin) {

                         System.out.println("available balance is " + currentUser.getBalance());}
                        else {
                            System.out.println("Incorrect pin...");
                        }

                        break;

                    case 2:
                        currentUser.withdraw();
                        break;

                    case 3:
                        currentUser.deposit();
                        break;

                    case 4:
                        System.out.println("Name = " + currentUser.getName());
                        System.out.println("Account No. = " + currentUser.getAccountNo());
                        System.out.println("Account balance is =" + currentUser.getBalance());
                        break;

                    case 5:
                        System.out.println("Thhank you....");
                        return;


                    default:
                        System.out.println("Enter valid choice .....");
                }
            }
            else{
                return;
            }
        }



    }

}
