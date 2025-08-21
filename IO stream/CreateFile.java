//create file

import java.io.*;
class CreateFile{
public static void main (String...a){

File f1 = new File("C:\\Users\\yusuf\\OneDrive\\Desktop\\Demo.txt");
try{
	
        if(f1.createNewFile()){
          System.out.println("File successfulyy created");
         }
     else{
           System.out.println("File already exists");
          }
		  System.out.println("Check existence : " + f1.exists());
		  System.out.println("Check writing permission : " + f1.canWrite());
		  System.out.println("Check Reading permission : " + f1.canWrite());
		  System.out.println("Check File or Directory : " + f1.canRead());
		  System.out.println("Check File or Directory : " + f1.isFile());
}
     catch(IOException e){
      System.out.println("File cannot be created");
     }
}

}