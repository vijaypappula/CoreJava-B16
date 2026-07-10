package FileHandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class TextFile {
	public static void main1(String[] args) throws IOException {
		
		File file=new File("D:\\Filehandling\\file.txt");	// to provide the path location
		
		FileWriter fw=new FileWriter(file); 	// to write the content in file
		BufferedWriter bw=new BufferedWriter(fw);
		bw.write("vijay");
		bw.newLine();
		bw.write("full stack developer");
		bw.newLine();
		bw.write("Guntur");
		bw.close();
		fw.close();
		System.out.println("file created successfully");
	}
	
	public static void main(String[] args) throws IOException {
		File file=new File("D:\\Filehandling\\file.txt");
		FileReader fr=new FileReader(file);
		BufferedReader br=new BufferedReader(fr);
		String line=br.readLine();
		
		while (line!=null) {
			System.out.println(line);
			line=br.readLine();
			
		}
		br.close();
		fr.close();
		
	}

}
