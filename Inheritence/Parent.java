//u cant extend final classs
//final class Parent{
 class Parent{
void show(){
System.out.print("Anything");
}

}
class Child extends Parent{

}


class Main{
public static void main(String []args){
	Parent obj1 = new Parent();
	Child obj = new Child();
	obj.show();
}
}