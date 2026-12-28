public class variablesday2 {

    public static void main (String args[]){

        int x = 100;
        long y = x;              //automatic
        int z = (int)9.8;  // 9 round nahi hota
       byte c = (byte)200;  //-56


       System.out.println(0.5 + 0.25 == 0.75); // true due to matched 
       System.out.println (0.1 + 0.2 == 0.3); // false due not matched 
       System.out.println(0.8 + 0.6 == 1.4); // true aya 

       double a = 0.1+0.2;
       double b = 0.3;
       System.out.println(Math.abs(a-b) < 1e-9);

       java.math.BigDecimal p= new java.math.BigDecimal("0.1");
       java.math.BigDecimal q = new java.math.BigDecimal("0.2");   
       System.out.println(p.add(q));

       //operators 
       int k = 345 ;
       System.out.println( k++ +  ++k);






    }

    }

    
