package filehandling;

import java.io.BufferedInputStream;
import java.io.FileInputStream;

public class BufferdInputStreamDemo {

	 public static void main(String[] args) {
	        try {
	            FileInputStream fis = new FileInputStream("C:\\File data\\test.txt");
	            BufferedInputStream bis = new BufferedInputStream(fis);

	            int j;
	            while ((j = bis.read()) != -1) {
	                System.out.print((char) j);
	            }

	            bis.close(); 
	            fis.close(); 

	        } catch (Exception e) {
	            System.out.println(e);
	        }
	    }
	}