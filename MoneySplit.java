import java.math.BigDecimal;
import java.util.Scanner;

public class MoneySplit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount: ");
        BigDecimal input = new BigDecimal(sc.next());

        if (input.signum() < 0) {
            System.out.println("Amount negative nahi ho sakta");
            return;
        }

        int totalPaise = input.movePointRight(2).intValueExact();
        int rupees = totalPaise / 100;
        int paise = totalPaise % 100;

        int[] notes = {2000, 500, 200, 100, 50, 20, 10, 5, 2, 1};

        for (int note : notes) {
            int count = rupees / note;
            if (count > 0) {
                System.out.println(note + " x " + count);
                rupees %= note;
            }
        }

        if (paise > 0) {
            System.out.println("Bache hue paise: " + paise);
        }
        sc.close();
    }
}