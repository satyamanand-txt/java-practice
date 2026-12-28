/*
 * Java Practice - Day 2: Variables
 * Topics:
 *  1. int, double, boolean, String
 *  2. Variable ki value badalna
 *  3. Arithmetic operators
 *  4. Type casting (double se int)
 *  5. long (int overflow se bachna)
 *  6. final variable
 *  7. post increment
 *  8. pre increment
 * 9 compound assignment
 * 
 */
public class variables {
    public static void main(String[] args) {

        // 1. int: poori sankhya
        int age = 20;
        System.out.println("my age is " + age);

        // double: dashmlav wali sankhya
        double price = 46.68;
        System.out.println("the price is " + price);

        // boolean aur String
        boolean ispass = true;
        String name = "satyam";
        System.out.println(name + " pass hai " + ispass);

        //  Variable ki value badalna
        int score = 67;
        System.out.println(score);
        score = 98;
        System.out.println(score);

        //  Arithmetic operators (a double hai  isliye 7 / 2 = 3.5)
        double a = 7;
        int b = 2;
        System.out.println("sum of a and b is " + (a + b));
        System.out.println("subtraction of a and b is " + (a - b));
        System.out.println("multiplication of a and b is " + (a * b));
        System.out.println("division of a and b is " + (a / b));
        System.out.println("modulus of a and b is " + (a % b));

        // 4. Type casting: dashmlav kat jaata hai, round nahi hota
        double d = 9.8;
        int x = (int) d;
        System.out.println(x);

        // 5. long: int ki limit se bade number ke liye
        long longg = 2147483647L;
        longg = longg + 1;
        System.out.println(longg);

        // 6. final: value dobara nahi badal sakti
        final int max = 100;
        // max = 200;  // ye line chalayi to compile error aayega
        System.out.println(max);
    

    int e = 5;
    int f = ++e;
    System.out.println(e);
    System.out.println(f);


   int total = 10;
   total+= 5 ;
   System.out.println(total);
   total *=2;
   System.out.println(total);
   total /=2;
   System.out.println(total);
   total %=2;
   System.out.println(total);





//    revision done 



}
}