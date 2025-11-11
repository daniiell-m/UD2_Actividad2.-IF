package ejercicio2;
import java.util.Scanner;

public class mayormenorigual {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc;
		int num1, num2;
		
		sc = new Scanner (System.in);
		System.out.println("Introduce un numero");
		num1=sc.nextInt();
		System.out.println("Introduce otro numero");
		num2=sc.nextInt();
		
		if (num1<num2) {
			System.out.println("El " + num2 + " es mayor");
		} else if (num2<num1) {
			System.out.println("El " + num1 + " es mayor");
		} else {
			System.out.println("Son iguales");
		}		
		sc.close();
	}

}