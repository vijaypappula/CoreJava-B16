package FileHandling;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializationTest {
	public static void main(String[] args) throws IOException {
		Customer c1=new Customer(101, "vijay",619461651 ,999,1563);
		//System.out.println(c1);
		FileOutputStream fos=new FileOutputStream("D:\\Filehandling\\customer.txt");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
							oos.writeObject(c1);
							oos.close();
							fos.close();
							System.out.println("Serialization done...");
							
	}

}
