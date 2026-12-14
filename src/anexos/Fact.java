package anexos;

public class Fact {
    public static void main(String[] args) {
        long r = factorial(4);
        System.out.println("4! = " + r);
    }

    static long factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        long resto = factorial(n - 1);
        return n * resto;
    }
}
