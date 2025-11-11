package ejercicio9;
import java.util.Scanner;

public class usuarioycontraseñalogin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc;
		String usuario, contraseña;
		
		sc = new Scanner (System.in);
		System.out.println("Introduce tu nombre de usuario");
		usuario=sc.nextLine();
		System.out.println("Introduce tu contraseña");
		contraseña=sc.nextLine();
		
		if(usuario.equals("ikaslea") && contraseña.equals("12345678")) {
			System.out.println("Bienvenido a tu cuenta");
		}else {
			System.out.println("Usuario o contraseña incorrect@");
		}
		sc.close();
	}

}
