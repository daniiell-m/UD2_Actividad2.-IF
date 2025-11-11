package ejercicio6;
import java.util.Scanner;

public class ejercicio6 {

	public static void main(String[] args) {
		
		int num1, num2, num3;
		Scanner sc;
		sc=new Scanner(System.in);
		
		System.out.println("Escribe un numero para hacer la suma");
		num1=sc.nextInt();
		System.out.println("Escribe otro numero para hacer la suma");
		num2=sc.nextInt();
		System.out.println("Escribe un ultimo numero para hacer la suma");
		num3=sc.nextInt();
		
		System.out.println("La suma de esos tres numeros es: " +(num1+num2+num3));
		System.out.println("Y la medie es: "+((num1+num2+num3)/3));
		
sc.close();
	}

}
