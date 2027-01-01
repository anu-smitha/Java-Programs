public class ArithmeticMenu {
    public static void main(String[] args) {
        int a = 20;
        int b = 10;
        int choice = 1;
        if (choice==1) {
            System.out.println("Addition: "+(a+b));
        } else if (choice==2) {
            System.out.println("Subtraction: "+(a-b));
        } else if (choice==3) {
            System.out.println("Multiplication: "+(a*b));
        } else if (choice==4) {
            System.out.println("Division: "+(a/b));
        } else {
            System.out.println("Invalid Choice");
        }
    }
}
