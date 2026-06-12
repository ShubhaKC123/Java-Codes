package com.gqt.filehandling.javacodes;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
public class FileHandlingProgram4 {

	public static void main(String[] args) throws FileNotFoundException,IOException {
		String p1 = "F:\\IOPrgs\\NM.jpg";
		String p2 = "F:\\IOPrgs\\NM1.jpg";
		
		FileInputStream fis = new FileInputStream(p1);
		BufferedInputStream bis = new BufferedInputStream(fis);
		int temp;
		FileOutputStream fos = new FileOutputStream(p2);
		BufferedOutputStream bos = new BufferedOutputStream(fos);
		
		while((temp=bis.read())!=-1) {
			bos.write(temp);
		}
		bos.close();
		bis.close();
		fos.close();
		fis.close();
		
	}

}
