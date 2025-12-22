package Execption;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class aula2 {

	public static void main(String[] args) {
		
		File file = new File("C:\\imagens\\1");
		Scanner sc = null;
		
		try {
			sc = new Scanner(file);
			while (sc.hasNextLine()) {
				System.out.println(sc.nextLine());
			}
		}
		catch (FileNotFoundException e ) {
			System.out.println("Error opening file:" + e.getLocalizedMessage());
		}
		finally {
			if (sc != null) {
				sc.close();
			}
		}
	}

}
