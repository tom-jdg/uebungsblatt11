package h2;

public class H2_main {

    private static long[] cache = new long[1001];

    public static void main(String[] args) {
        benchmark(40);
    }

    public static void benchmark(int n) {
        long startTime, endTime;

        startTime = System.nanoTime();
        long resultFib = fibonacci(n);
        endTime = System.nanoTime();
        System.out.println("Elapsed nanoseconds (fibonacci): " + (endTime - startTime));
        System.out.println("Result: " + resultFib);

        startTime = System.nanoTime();
        long resultCached = fibonacciCached(n);
        endTime = System.nanoTime();
        System.out.println("Elapsed nanoseconds (fibonacciCached): " + (endTime - startTime));
        System.out.println("Result: " + resultCached);

        startTime = System.nanoTime();
        long resultIter = fibonacciIterative(n);
        endTime = System.nanoTime();
        System.out.println("Elapsed nanoseconds (fibonacciIterative): " + (endTime - startTime));
        System.out.println("Result: " + resultIter);
    }

    public static long fibonacci(int n) {
        if (n <= 2) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static long fibonacciCached(int n) {
        if (n <= 2) {
            return 1;
        }
        if (cache[n] != 0) {
            return cache[n];
        }
        long result = fibonacciCached(n - 1) + fibonacciCached(n - 2);
        cache[n] = result;
        return result;
    }

    public static long fibonacciIterative(int n) {
        if (n <= 2) {
            return 1;
        }
        long f1 = 1;
        long f2 = 1;
        long fn = 0;
        for (int i = 3; i <= n; i++) {
            fn = f1 + f2;
            f1 = f2;
            f2 = fn;
        }
        return fn;
    }
}