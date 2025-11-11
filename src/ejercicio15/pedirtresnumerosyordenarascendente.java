package ejercicio15;
import java.util.Scanner;

public class pedirtresnumerosyordenarascendente {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc;
		int num1, num2, num3;
		
		sc = new Scanner (System.in);
		System.out.println("Introduce un numero para ordenarlos de forma ascendente");
		num1=sc.nextInt();
		System.out.println("Introduce otro numero");
		num2=sc.nextInt();
		System.out.println("Introduce otro numero");
		num3=sc.nextInt();
		
		if (num1<num2 && num1<num3){
			System.out.println("Los numeros en ascendente son => I. "+num2+" II. "+num3+" III. "+num1);
		}else if (num1>num2 && num1>num3) {
			System.out.println("Los numeros en ascendente son => I. "+num3+" II. "+num2+" III. "+num1);
		}else if (num2<num1 && num2<num3) {
			System.out.println("Los numeros en ascendente son => I. "+num2+" II. "+num3+" III. "+num1);
		}else if (num2>num1 && num2>num3) {
			System.out.println("Los numeros en ascendente son => I. "+num3+" II. "+num1+" III. "+num2);
		}else if (num3<num1 && num3<num2) {
			System.out.println("Los numeros en ascendente son => I. "+num3+" II. "+num2+" III. "+num1);
		}else if (num3>num1 && num3>num2) {
			System.out.println("Los numeros en ascendente son => I. "+num1+" II. "+num2+" III. "+num3);
		}
		
		sc.close();
	}

}
