package JAVA_CLS;

import java.util.Scanner;

/*
1. Check Number is Multiple of Both 3 and 5
2. Check Last Character is Vowel
3. Check Square of Number is Greater Than 100
4. Check Two Numbers Have Same Last Digit
*/
public class ifTask {
    static Scanner sc=new Scanner(System.in);
    public static void main(String[]args){
        System.out.println(ThreeAndFive());
        System.out.println(checkLastCharacter());
        System.out.println(checkSquareNumber());
        System.out.println(sameLastDigit());

    }
    public static String ThreeAndFive(){
        System.out.print("Enter the number: ");
        int number=sc.nextInt();
        if(number%3==0&&number%5==0){
            System.out.println(number+" is 15multiple of Both 3 and 5 ");
        }else{
            System.out.println(number+" is can't multiple of Both 3 and 5");
        }
        System.out.println();
        return "\t\tNext method...!";
    }
    public static String checkLastCharacter(){
        System.out.println();
        System.out.print("Enter the String: ");
        String str =sc.next();

        char lastChar = str.charAt(str.length() - 1);

        if ("aeiouAEIOU".indexOf(lastChar) != -1) {
            System.out.println("Last character is a vowel");
        } else {
            System.out.println("Last character is not a vowel");
        }
        System.out.println();
        return "\t\tNext method...!";
    }
    public static String checkSquareNumber(){
        System.out.println();
        System.out.print("Enter the number: ");
        int number=sc.nextInt();
        int square=number*number;
        if(square>100){
            System.out.println(number+" square is "+square+" Greater then 100");
        }else{
            System.out.println(number+" square is "+square+" Not Greater then 100");
        }
        System.out.println();
        return "\t\tNext method...!";
    }
    public static String sameLastDigit(){
        System.out.println();
        System.out.print("Enter the I'st number: ");
        int num1=sc.nextInt();
        System.out.print("Enter the II'nd number: ");
        int num2=sc.nextInt();
        int n1=num1%10;
        int n2=num2%10;

        if(n1==n2){
            System.out.println(num1+" and "+num2+" last digits are same");
        }else {
            System.out.println(num1+" and "+num2+" last digits are not same");

        }
        System.out.println();
        return "\u001B[3m\t\tDone All The Task...!\u001B[0m";
    }
}
