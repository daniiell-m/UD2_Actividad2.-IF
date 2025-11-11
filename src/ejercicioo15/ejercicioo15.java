package ejercicioo15;
import java.util.Scanner;

public class ejercicioo15 {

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
		
		if(num1<num2 && num1<num3) {
			System.out.println("Los numeros en forma ascendente son ==> I: " +num2+ " II: "+num3+ " III: "+num1);
		}else if(num1>num2 && num1>num3) {
			System.out.println("Los numeros en forma ascendente son ==> I: " +num3+ " II: "+num2+ " III: "+num1);
		}else if(num2<num1 && num2<num3) {
			System.out.println("Los numeros en forma ascendente son ==> I: " +num2+ " II: "+num3+ " III: "+num1);
		}else if(num2>num1 && num2>num3) {
			System.out.println("Los numeros en forma ascendente son ==> I: " +num3+ " II: "+num1+ " III: "+num2);
		}else if(num3<num1 && num3<num2) {
			System.out.println("Los numeros en forma ascendente son ==> I: " +num3+ " II: "+num2+ " III: "+num1);
		}else if(num3>num1 && num3>num2) {
			System.out.println("Los numeros en forma ascendente son ==> I: " +num1+ " II: "+num2+ " III: "+num3);
		}
		
sc.close();
	}
}