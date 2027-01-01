import java.util.Scanner;


public class ToBinary {
    public static  void main ( String[] args){
        Scanner Tc = new Scanner (  System.in);

        System.out.print("enter number:");
        int n = Tc.nextInt();
        String result = "";
     
        while(n > 0 ) {
            int rem = n % 2; //remainder
            result = rem + result; //
            n = n/2;
        }
        System.out.println("binary:"+ result);
        Tc.close();
    }
}
