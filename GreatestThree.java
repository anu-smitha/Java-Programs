public class GreatestThree {
    public static void main(String[] args) {
        int a = 25;
        int b = 42;
        int c = 18;
        if (a >= b && a >= c) {
            System.out.println(a + " is the greatest");
        } else if (b >= a && b >= c) {
            System.out.println(b + " is the greatest");
        } else {
            System.out.println(c + " is the greatest");
        }
    }
}

