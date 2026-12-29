package svpp3;
import java.io.*;
public class File_exception_handling {
	public static void main(String[] args) {
	
	try {
		FileReader file = new FileReader("student.txt");
		System.out.println("file   open by chandan0");
		file.close();
	}
	catch(IOException e ){
		System.out.println(e.getMessage());
	}
	}
}
