package ejercicio14;
import java.util.Scanner;

public class ejercicio14 {

	public static void main(String[] args) {
		
		int num1, num2, num3;
		Scanner sc;
		sc=new Scanner(System.in);
		
		System.out.println("Escribe un numero y te digo si los has puesto en orden ascendentes");
		num1=sc.nextInt();
		System.out.println("Escribe otro numero y te digo si los has puesto en orden ascendentes");
		num2=sc.nextInt();
		System.out.println("Escribe un ultimo numero y te digo si los has puesto en orden ascendentes");
		num3=sc.nextInt();
		
		if(num1<num2 && num2<num3) {
			System.out.println("Los tres numeros que has puesto SON ascendentes");
		}else {
			System.out.println("Los numeros que has puesto NO son ascendentes");
		}
sc.close();
	}

}
