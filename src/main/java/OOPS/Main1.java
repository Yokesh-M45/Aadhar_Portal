package OOPS;

import java.util.Scanner;

public class Account {
    static Scanner sc = new Scanner(System.in);
     public static void Deposting(){
        System.out.print("Enter the Deposting amount: ");
        int depost= sc.nextInt();
        Bank_Account bk=new Bank_Account();
         int i = bk.getBalance() + depost;

     }
    public static void Withdrawn(){
        System.out.print("Enter the Withdrawn amount: ");
        int withdraw = sc.nextInt();
        Bank_Account bk=new Bank_Account();
        int i= bk.getBalance()-withdraw;
    }
}
