public class PalindromeNumber {
    public static void main(String[] args) {
        int a=121;
        int temp=a;
        int rev=0;
        while (a> 0) {
            int digit=a%10;
            rev=(rev*10) + digit;
            a=a/10;
        }
        if (temp==rev){
            System.out.println("Palindrome Number");
        }else{
            System.out.println("Not a Palindrome Number");
        }
    }
}
