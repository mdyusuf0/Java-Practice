class Bit{
public static void main(String []args){
	
int n = 5;
int pos = 1;
int shift = 1<<pos;


//
if((shift & n )==0){
System.out.println("Bit was Zero");
}
else
{System.out.println("Bit was non Zero");
}

//set bit operation
int newNum= shift | n;
System.out.println(newNum);
}
}
