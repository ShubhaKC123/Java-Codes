package com.gqt.filehandling.javacodes;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
public class FileHandlingProgram1 {

	public static void main(String[] args) throws FileNotFoundException,IOException {
		String p1 = "F:\\IOPrgs\\Input.txt";
		String p2 = "F:\\IOPrgs\\Output.txt";
		
		FileInputStream fis = new FileInputStream(p1);
		int temp;
		FileOutputStream fos = new FileOutputStream(p2);
		
		while((temp=fis.read())!=-1) {
			fos.write(temp);
		}
		
		fos.close();
		fis.close();
		
	}

}
