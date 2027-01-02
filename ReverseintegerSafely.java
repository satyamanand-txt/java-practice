public class  ReverseintegerSafely {

    public static void main(String[] args) {
        int[] tests = {120, -123, 1534236469, 12345};
        for (int number : tests) {
            System.out.println(number + " -> " + reverseInteger(number));
        }
    }

    public static int reverseInteger(int num) {
        int reversed = 0;
        while (num != 0) {
            int digit = num % 10;

            if (reversed > Integer.MAX_VALUE / 10
                || (reversed == Integer.MAX_VALUE / 10
                    && digit > Integer.MAX_VALUE % 10)) {
                return 0;
            }
            if (reversed < Integer.MIN_VALUE / 10
                || (reversed == Integer.MIN_VALUE / 10
                    && digit < Integer.MIN_VALUE % 10)) {
                return 0;
            }

            reversed = reversed * 10 + digit;
            num /= 10;
        }
        return reversed;
    }
}