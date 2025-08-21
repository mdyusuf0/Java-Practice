// fibonnaci series
//add two previos terms

class FibonacciSeries{
	public static void Fibonacci(int a, int b , int n){
		if( n==0){
			return;
		}
		int c = a+b;
		System.out.println(c);
		Fibonacci(b, c, n-1);
	}

public static void main(String[]args)
     {   
	 int a = 0;
	 int b = 1;
	 System.out.println(a);
	 System.out.println(b);
	 int n= 11;
	 int c;
	 Fibonacci(a , b , n-2);
     }
}