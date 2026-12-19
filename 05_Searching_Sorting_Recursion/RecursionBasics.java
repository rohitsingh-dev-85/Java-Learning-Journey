import java.util.HashMap;
import java.util.Map;

public class RecursionBasics {
    public static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static long fibMemo(int n, Map<Integer, Long> memo) {
        if (n <= 1) return n;
        if (memo.containsKey(n)) return memo.get(n);
        long res = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        memo.put(n, res);
        return res;
    }

    public static double fastPower(double x, int n) {
        if (n == 0) return 1;
        if (n < 0) return 1.0 / fastPower(x, -n);
        double half = fastPower(x, n / 2);
        return (n % 2 == 0) ? half * half : half * half * x;
    }

    public static void main(String[] args) {
        System.out.println("5! = " + factorial(5));
        System.out.println("fib(10) = " + fibMemo(10, new HashMap<>()));
        System.out.println("2^10 = " + fastPower(2, 10));
    }
}
