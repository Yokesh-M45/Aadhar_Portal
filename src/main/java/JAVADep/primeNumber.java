package JAVA_CLS;

public class primeNumber {
    public static void main(String[] args) {

        int primecount=0;
        for (int number=2;primecount<3&&number<=59;number++){
            if (isPrime(number)){
            System.out.println(number+" This number is prime number");
            primecount++;
//            if (primecount==3){
//                break;
//            }
}
        }
        System.out.println("Total number of Prime Number is "+primecount+" numbers");


    }
    public static boolean isPrime(int number1){
        if (number1<=1)
            return false;
        for(int i=2;i<=number1/2;i++){
            if(number1%i==0)
                return false;
        }return true;
    }


}

