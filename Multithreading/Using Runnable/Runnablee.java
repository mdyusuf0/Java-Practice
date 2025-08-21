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
	public class Runnablee {
		
		public static void main(String...a){
			
			M_thread obj = new M_thread();
            N_thread obj2 = new N_thread();
			Thread t1 = new Thread(obj);
			Thread t2 = new Thread(obj2);
            t1.start();
			t2.start();
			
		}
	}
