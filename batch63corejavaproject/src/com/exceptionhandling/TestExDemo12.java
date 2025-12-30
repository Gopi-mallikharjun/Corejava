package com.exceptionhandling;

//WAP to create a file through Java programming using File class...?
import java.io.File;
import java.io.IOException;

public class TestExDemo12 {

	public static void main(String[] args) {
		System.out.println("Main method started !");
		File f = new File("C:\\Users\\Gopi_03\\Music\\Test\\Gopi.doc");

		try {
			f.createNewFile();// Unhandled exception type IOException
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println("Main method ended !");

	}

}
