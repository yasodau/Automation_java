package day18;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Filesorce {

	public static void main(String[] args) throws IOException {
		
		File src = new File("C:\\Users\\kittu\\OneDrive\\Desktop\\username krishna.txt");
		
		FileInputStream fis = new FileInputStream(src);
		
		Properties p = new Properties();
		
		p.load(fis);
		
		String s = p.getProperty("username");
		
		System.out.println(s);
	}

}
