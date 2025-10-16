package application;
import java.util.Locale;
import java.util.Scanner;

import ententies.Student;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		Student student = new Student();
		
		student.name = sc.nextLine();
		student.n1 = sc.nextDouble();
		student.n2 = sc.nextDouble();
		student.n3 = sc.nextDouble();
		
		System.out.printf("NOTA FINAL = %.2f%n", student.finalGrade());
		
		if (student.finalGrade()>= 60) {
			System.out.print("APROVADO");
		} else {
			System.out.println("REPROVADO");
			System.out.printf("FALTARAM = %.2f PONTOS %n", student.missingPoint());
		}
				
		sc.close();
	}

}
