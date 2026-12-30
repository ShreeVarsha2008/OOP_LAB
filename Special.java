public class Special {
    public static void main(String[] args) {
        int n = 1234, sum = 0;
        while (n > 0) {
            sum = sum + n % 10;
            n = n / 10;
        }
        if (sum % 2 == 0) {
            System.out.println("Special number");
        } else {
            System.out.println("Not a special number");
        }
    }
}