class Employee{
int id;
String name;
Employee(int id, String name){

this.id =id;
this.name=name;
}


public String toString()
{	
	return"ID: " + id + " NAME : " + name;
}


public static void main(String...args){
	Employee obj = new Employee(1,"Yusuf");
	System.out.println(obj);
}


}