package JAVA_CLS;

import java.util.Scanner;

public class nestedIfTask {
    static Scanner sc=new Scanner(System.in);
    public static void main(String[]args){
        System.out.println(loginDetails());
        System.out.println(onlineClass());
        System.out.println(appPermission());
        System.out.println(shoppingAccount());

    }
/*
1. Write a Java program to check login details:
If user name valid then only check password
*/
    public static String loginDetails(){
        System.out.print("Enter the Username: ");
        String username=sc.next();
        if (username.equals("YOGI")){
            System.out.print("Enter the Password: ");
            String password=sc.next();
            if (password.equals("OPEN")){
                System.out.print("Login Successfully...");
            }else {
                System.out.println("Invaild Password...");
            }
        }else {
            System.out.println("Invaild Username...");
        }
        System.out.println();
        return "\t\tMove on online class...";
    }
/*
2. Write a Java program for online class access:
If student is logged in, then
If camera permission is allowed → "Camera Enabled"
If microphone permission is allowed → "Microphone Enabled"
If internet is connected → "Class Ready"
Else → "Login Required"
*/
    public static String onlineClass(){
        System.out.println();
        System.out.println("Student is Logged in...");
        System.out.print("Please allow your camera: ");
        String cam=sc.next();
        if (cam.equals("allow")){
            System.out.println("Camera Enabled...");
            System.out.print("Please enabled your Microphone: ");
            String micph=sc.next();
            if (micph.equals("enabled")){
                System.out.println("Microphone Enabled...");
                System.out.print("Please connect your Internet:");
                String inter=sc.next();
                if (inter.equals("connected")){
                    System.out.println("Class Ready...");
                }
                else
                {
                    System.out.println("Check your internet connection...");
                }
            }
            else
            {
                System.out.println("Enable your MicroPhone Connection...");
            }
        }
        else
        {
            System.out.println("Enable your Camera Access...");
        }
        System.out.println();
        return "\t\tMove on app permissions...";
    }
/*
3.Write a Java program to check app permissions:
If app is installed, then
If location permission is allowed → "Location Enabled"
If storage permission is allowed → "Storage Enabled"
If notification permission is allowed → "Notifications Enabled"
Else → "App Not Installed"
*/
    public static String appPermission(){
        System.out.println();
        System.out.print("Open the App");
        String app=sc.next();
        if (app.equals("open")) {
            System.out.println("App is Installed...");
            System.out.print("Please allow location: ");
            String loc = sc.next();
            if (loc.equals("allow")) {
                System.out.println("\t\tLocation Enabled..");
                System.out.print("Please allow storage: ");
                String storage = sc.next();
                if (storage.equals("allow")) {
                    System.out.println("\t\tStorage Enabled..");
                    System.out.print("Please allow notification: ");
                    String notifi = sc.next();
                    if (notifi.equals("allow")) {
                        System.out.println("\t\tNotifications Enabled..");
                        System.out.print("\t\t\t\tApp Successfully Installed....");
                    }else {
                        System.out.println("Please enabled notification...");
                    }
                }else {
                    System.out.println("Please enabled Storage...");
                }
            }else {
                System.out.println("Please enabled Location...");
            }

        }else {
            System.out.println("App Not Installed..");
        }
        return "\t\tMove on shopping account...";
    }
    /*
*
4. Write a Java program for shopping account:
If user is logged in, then
If address is added → "Address Added"
If payment method is saved → "Payment Ready"
If wishlist is not empty → "Wishlist Available"
Else → "Login to Continue"
* */
    public static String shoppingAccount(){
        System.out.println();
        System.out.print("Do you have an account? ");
        String acc=sc.next();
        if (acc.equals("Yes")){
            System.out.println("\t\tLog in Successfully...");
            System.out.print("Add your Address: ");
            String add=sc.next();
            if (add.equals("address")){
                System.out.println("\t\tAddress Added...");
                System.out.print("Please comform payment method: ");
                String pay=sc.next();
                if (pay.equals("gpay")){
                    System.out.println("\t\tPayment Ready..");
                    System.out.print("Currently wishlist available? ");
                    String wish=sc.next();
                    if (wish.equals("Yes")){
                        System.out.println("\t\t\t\tShopping Account Is Ready...");
                    }else {
                        System.out.println("Wishlist is Empty..");
                    }
                }else {
                    System.out.println("Please add your payment method");
                }
            }else {
                System.out.println("Please add your address");
            }
        }else {
            System.out.println("1st create a account");
        }
        System.out.println();
        return "\u001B[3m\t\tDone All The Task...!\u001B[0m";
    }

}
