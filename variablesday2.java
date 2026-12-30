public class variablesday2 {

    public static void main(String[] args) {

        // casting
        int x = 100;
        long y = x;                 // widening, automatic
        int z = (int) 9.8;          // 9, round nahi hota, decimal kat jata hai
        byte c = (byte) 200;        // -56, overflow hokar ghoom jata hai
        System.out.println(x + " " + y + " " + z + " " + c);

        // floating point
        double s1 = 0.5 + 0.25;
        double s2 = 0.1 + 0.2;
        double s3 = 0.8 + 0.6;

        System.out.println(s1 == 0.75);   // true, exact numbers hain
        System.out.println(s2 == 0.3);    // false, binary me exact nahi
        System.out.println(s3);           // result print karke dekho

        double a = 0.1 + 0.2;
        double b = 0.3;
        System.out.println(Math.abs(a - b) < 1e-9);   // true, difference bahut chhota

        // BigDecimal, hamesha String se banao
        java.math.BigDecimal p = new java.math.BigDecimal("0.1");
        java.math.BigDecimal q = new java.math.BigDecimal("0.2");
        System.out.println(p.add(q));                 // 0.3

        // increment
        int k = 345;
        System.out.println(k++ + ++k);   // 345 + 347 = 692

        // final array
        final int[] arr = {1, 2, 3};   // arr ka address final hai, andar ki value badal sakti hai
        arr[0] = 99;                   // chalega
        // arr = new int[5];           // error, naya array nahi de sakte
        System.out.println(arr[0]);    // 99

        // var
        var n = 10;
        // n = "hello";                // error, n int hai, String nahi aa sakta
        System.out.println(n);
    }
}