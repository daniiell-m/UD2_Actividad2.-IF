package ejercicio13;
import java.util.Scanner;

public class pedirnumydecirquenotaes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc;
		int nota;
		
		sc = new Scanner (System.in);
		System.out.println("Dime un numero y te digo que nota te corresponde");
		nota=sc.nextInt();
		
		if (nota>=0 && nota<=4.9){
			System.out.println("Insuficiente");
		} else if (nota>=5 && nota<=5.9){
			System.out.println("Suficiente");
		} else if (nota>=6 && nota<=7.9) {
			System.out.println("Bien");
		} else if (nota>=7 && nota<=8.9) {
			System.out.println("Muy bien");
		} else if (nota>=9 && nota<=10) {
			System.out.println("Sobresaliente");
		} else {
			System.out.println("Error");
		}
		sc.close();
	}

}
