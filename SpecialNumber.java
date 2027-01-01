public class SpecialNumber {
    public static void main(String[] args) {
        int num = 246;
        int sum = 0;
        while (num > 0) {
            int digit = num % 10;
            sum = sum + digit;
            num = num / 10;
        }
        if (sum % 2 == 0) {
            System.out.println("Special Number");
        } else {
            System.out.println("Not a Special Number");
        }
    }
}
