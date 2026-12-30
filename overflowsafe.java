public class overflowsafe {

    static boolean willOverflow(int a, int b) {
        if (a > 0 && b > 0 && a > Integer.MAX_VALUE - b) {
            return true;
        }
        if (a < 0 && b < 0 && a < Integer.MIN_VALUE - b) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(willOverflow(2000000000, 2000000000));
        System.out.println(willOverflow(10, 20));
        System.out.println(willOverflow(-2000000000, -2000000000));
    }
}