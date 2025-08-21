//interface using interface class

 interface Interface{
	 public int area();
	 static double pi = 3.1444;
	

}
class Circle implements Interface{
	 public int area(){
		  
		  int r =4;
		double area2 = Interface.pi*r*r;
		System.out.println("area of Circle : "+ area2);  
		  return 0;
	  }
}
class Rectangle implements Interface{
	
	public int area(){
		int l=4; int b=9;
		int area1 = l*b;
		System.out.println("area of Rectangle : "+ area1);
		return 0;
	}
	
	
}	
public class Mainclass {
public static void main(String [] args){
	
	Circle obj = new Circle();
	Rectangle obj1 = new Rectangle();
	obj1.area();
	obj.area();
}
}
