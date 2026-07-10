package FileHandling;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSerializationTest {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		FileInputStream fis=new FileInputStream("D:\\Filehandling\\customer.txt");
		ObjectInputStream ois=new ObjectInputStream(fis);
		   				Object obj= ois.readObject();
		   				  ois.close();
		   				  fis.close();
		   				  System.out.println(obj);
		
	}

}
