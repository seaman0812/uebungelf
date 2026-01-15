package h2;
import java.lang.System;

public class H2_main {
	
	static int [] a = new int[1000];
	
	public static void main(String[] args) {
		
		benchmark(20);
		
		//System.out.println(fibonacci (14));
		//System.out.println(fibonacciCached(14));
		//System.out.println(fibonacciIterativ(14));
	}
	
	public static int fibonacci(int n) {
		if (n== 1 || n==2) return 1;
		return fibonacci(n-1) + fibonacci(n-2);
		
	}
	
	public static int fibonacciCached (int n) {
		if (n <= 2) return 1;
		
		if (a[n] != 0) return a[n];
		
		a[n] = fibonacciCached(n-1) + fibonacciCached(n-2);
		return a[n];
		
	}
	
	public static int fibonacciIterativ(int n) {
		int a = 1;
		int b = 1;
		int summe =0;
		
		for (int i = 0; i< n-2;i++) {
			if (n==1 || n==2) return 1;
			
			summe = a+b;
			b=a;
			a= summe;
		}
		return summe;
	}
	
	public static void benchmark(int n) {
		long startTime1 = System.nanoTime();
		System.out.println(fibonacci(n));
		long endTime1 = System.nanoTime();
		long duration1 = endTime1 - startTime1;
		System.out.println("Elapsed nanoseconds (fibonacci(" + n + "): " + duration1);
		
		
		long startTime2 = System.nanoTime();
		System.out.println(fibonacciCached(n));
		long endTime2 = System.nanoTime();
		long duration2 = endTime2 - startTime2;
		System.out.println("Elapsed nanoseconds (fibonacciCached(" + n + "): " + duration2);
		
		
		long startTime3 = System.nanoTime();
		System.out.println(fibonacciIterativ(n));
		long endTime3 = System.nanoTime();
		long duration3 = endTime3 - startTime3;
	
		System.out.println("Elapsed nanoseconds (fibonacciIterativ(" + n + "): " + duration3);
	}
	
}
