// print sum of natural no from 1 to natural
class NaturalNumberSum{
	public static int Recursion(int n){
		if (n==0){
			return 0;
		}	
		else{
			System.out.println(n);
		return n + Recursion(n-1);
		}
	}
public static void main(String...a){
	int n = 8;
	int sum =Recursion(n);
	System.out.println("Sum is: " + sum); 
	
   }
}