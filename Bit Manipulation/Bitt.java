//array declare
//variable t store size of stack in integer
//declarea a constructor passing any value
//declare a push function
//declare a pop function

class Stack{
private int[] array;
private int size;

int i ndex = -1;
public Stack(int size){
this.size=size;
this.array=new int[size];

}
public void push(int item){
	index++;
	this.array[index]=item;
	
}
public int pop(){
	
int value =this.array[index];
index--;
return value;	
}
public isempty(){
if(size==-1){
throw new RuntimeException
public void print(){
for(int i=0; i <=index; i++){
System.out.println(this.array[i]);
}
}

public static void main(String[]args){
	Stack obj = new Stack(5);
	
	obj.push(5);
	obj.push(4);
	obj.push(3);
obj.print();
	}
}