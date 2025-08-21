class M_thread implements Runnable{
	
	public void run(){
		int i =0;
		while(i<100){
		System.out.println("This is thread");
		i++;
		}
	}
	
}
class N_thread implements Runnable{
             public void run(){
				 int i =0;
		while(i<100){
               System.out.println("This is wire");
			   i++;
}
			 }
}
	public class Mainclass {
		
		public static void main(String...a){
			
			M_thread t1 = new M_thread();
            N_thread t2 = new N_thread();
            t1.start();
			t2.start();
			
		}
	}
