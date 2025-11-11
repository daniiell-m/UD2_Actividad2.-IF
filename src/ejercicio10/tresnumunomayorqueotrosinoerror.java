package ejercicio10;
import java.util.Scanner;

public class tresnumunomayorqueotrosinoerror {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc;
		int num1, num2, num3;
		// pide numero
		sc = new Scanner (System.in);
		System.out.println("Introduce un numero");
		num1=sc.nextInt();
		System.out.println("Introduce un numero que sea mayor que el introducido anteriormente");
		num2=sc.nextInt();
		System.out.println("Introduce un numero que sea mayor que los introducidos anteriormente");
		num3=sc.nextInt();
		// compara numeros
		if (num2<num1) {
			System.out.println("Error");
		} else if (num3<num2) {
			System.out.println("Error");
		} else {
			System.out.println("Enhorabuena");
		}
		sc.close();
	}

}
