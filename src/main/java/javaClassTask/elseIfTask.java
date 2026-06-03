package JAVA_CLS;

import java.util.Scanner;

public class elseIfTask {
    static Scanner sc=new Scanner(System.in);
    public static void main(String[]args){
        System.out.println(Grade());
        System.out.println(typeOfDay());
        System.out.println(browserName());
        System.out.println(traffisLights());

    }
/*1.Write a Java program to print the grade based on remarks entered by the user.
            Ex. - grade A -> Excellent
                  grade B -> Very Good....*/
    public static String Grade(){
        System.out.print("Enter the your mark: ");
        int mark=sc.nextInt();
            if (mark >= 90) {
                System.out.println("Grade A --> Excellent");
            } else if (mark >= 80) {
                System.out.println("Grade B --> Very Good");
            } else if (mark <= 70) {
                System.out.println("Grade c --> Good");
            }else if(mark<=60){
                System.out.println("Grade D--> Okay");
            }else {
                System.out.println("Grade E --> Not Bad");
            }
        System.out.println();
        return "\t\tMove on Type of Days...!";
    }
/*2. Write a Java program to check the type of day:
"monday" to "friday" → "Working Day"
"saturday" → "Half Day"
"sunday" → "Holiday"
Otherwise → "Invalid Day"*/
    public static String typeOfDay(){
        System.out.println();
        System.out.print("Enter your Day: ");
        String day=sc.next();
        if (day.equals("monday")||day.equals("tuesday")|| day.equals("wednesday")||
            day.equals("thursday")||day.equals("friday"))
        {
            System.out.println(day+" is Working Day");
        }
        else if (day.equals("saturday"))
        {
            System.out.println(day+" is Half Day");
        }
        else if (day.equals("sunday"))
        {
            System.out.println(day+" is Hoil Day");
        }
        else
        {
            System.out.println("Invaild Week Day");
        }
        System.out.println();
        return "\t\tMove on Browser name...!";
    }
/*3. Write a Java program to print the browser name based on choice:
"chrome" → "Google Chrome"
"firefox" → "Mozilla Firefox"*/
    public static String browserName(){
        System.out.println();
        System.out.print("Enter your Browser name :");
        String browser =sc.next();
        if (browser.equals("chrome")){
            System.out.println("Google Chrome");
        } else if (browser.equals("firefox")) {
            System.out.println("Mozila Firefox");
        }else if (browser.equals("edge")) {
            System.out.println("Microsoft Edge");
        }else if (browser.equals("mini")) {
            System.out.println("Opera Mini");
        }else{
            System.out.println("Invalid Browser name");
        }
        System.out.println();
        return "\t\tMove on Traffic color...!";
    }

/*4. Write a Java program to display action based on traffic light color:
"red" → "Stop"
"yellow" → "Get Ready"
"green" → "Go"
*/
    public static String traffisLights(){
        System.out.println();
        System.out.print("Enter the Traffic Color: ");
        String color=sc.next();
        if (color.equals("red")){
            System.out.println("Stop...");
        }else if (color.equals("yellow")){
            System.out.println("Get Ready...");
        }else if (color.equals("green")){
            System.out.println("Go....");
        }else {
            System.out.println("Invalid Traffic color");
        }
        System.out.println();
        return "\u001B[3m\t\tDone All The Task...!\u001B[0m";
    }
}
