public class swap {
    public static void main (String[]
        args){
//swap numbers temp

      int a = 10;
      int b = 20;
      int temp = a;
      a = b;
      b = temp;
 System.out.println(a + " " + b);

// plus aur minus  (oveerflow risk)
a= 2000000000;
b = 2000000000 ;
a = a + b ;
// b = a-b;
// a = a-b;
System.out.println(a + " " + b);


// XOR SWAP 
int g =5;
int f = 3;
System.out.println("Before: a=" + a +"b ="+b);
g = g ^ f;   // g = 5 ^ 3 = 6
f = g ^ f;   // f = 6 ^ 3 = 5
g = g ^ f;   // g = 6 ^ 5 = 3

 
System.out.println("g = " + g + ", f = " + f);



        }
    
    
}
