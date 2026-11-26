package Prog;

import java.util.Scanner;

public class Pasapalabra {

	// crear las preguntas y las respuestas para las vocales A E I O U
	// constantes de tipo string
	private static String pregunta_a = "Con la A: Elemento químico gaseoso, incoloro e inodoro, esencial para la respiración.";

	private static String respuesta_a = "AIRE";

	private static String pregunta_e = "Con la E: Instrumento o máquina que sirve para extinguir incendios";

	private static String respuesta_e = "EXTINTOR";

	private static String pregunta_i = "Con la I: Lugar o espacio físico donde se realiza una actividad laboral";

	private static String respuesta_i = "INSTALACION";

	private static String pregunta_o = "Con la O: Organismo internacional de las Naciones Unidas que mejora las condiciones laborales";

	private static String respuesta_o = "OIT";

	private static String pregunta_u = "Con la U: Conjunto de normas o leyes vigentes en un territorio";

	private static String respuesta_u = "UBICACION";

	/////////////////////////////////////////////////////////////////////

	private static String pasapalabra = "pasapalabra";

	//////////////////////////////////////////////////////////////////////////

	private static int estadosincontestar = 0;
	private static int estadoacertada = 1;
	private static int estadofallada = 2;

	/////////////////////////////////////////////////////////////////////////
	public static Scanner teclado = new Scanner(System.in);

	/////////////////////////////////////////////////////////////////////////

	public static void main(String[] args) {
		
		int numeroaciertos = 0;
		int numerofallos = 0;

		int estadopreguntaA = estadosincontestar;
		int estadopreguntaE = estadosincontestar;
		int estadopreguntaI = estadosincontestar;
		int estadopreguntaO = estadosincontestar;
		int estadopreguntaU = estadosincontestar;

		System.out.println("bienvenido a pasapalabra a zabi, si quieres pasar de palabra escribe (pasapalabra)");

		System.out.println(pregunta_a);
		String respuesta = teclado.nextLine();
		if (estadopreguntaA == estadosincontestar) {
			if (respuesta.equalsIgnoreCase(pasapalabra)) { // <--------- hacer constante
				System.out.println("siguente pregunta");
			} else {
				if (respuesta.equalsIgnoreCase(respuesta_a)) {
					System.out.println("la neta guey si es");
					estadopreguntaA = estadoacertada;
					numeroaciertos++;
				} else {
					System.out.println("esta mal weey");
					estadopreguntaA = estadofallada;
					numerofallos++;
				}
			}
		}

		System.out.println(pregunta_e);
		respuesta = teclado.nextLine();
		if (estadopreguntaA == estadosincontestar) {
			if (respuesta.equalsIgnoreCase(pasapalabra)) { // <--------- hacer constante
				System.out.println("siguente pregunta");
			} else {
				if (respuesta.equalsIgnoreCase(respuesta_e)) {
					System.out.println("la neta guey si es");
					estadopreguntaE = estadoacertada;
					numeroaciertos++;
				} else {
					System.out.println("esta mal weey");
					estadopreguntaE = estadofallada;
					numerofallos++;
				}
			}
		}

		System.out.println(pregunta_i);
		respuesta = teclado.nextLine();
		if (estadopreguntaA == estadosincontestar) {
			if (respuesta.equalsIgnoreCase(pasapalabra)) { // <--------- hacer constante
				System.out.println("siguente pregunta");
			} else {
				if (respuesta.equalsIgnoreCase(respuesta_i)) {
					System.out.println("la neta guey si es");
					estadopreguntaI = estadoacertada;
					numeroaciertos++;
				} else {
					System.out.println("esta mal weey");
					estadopreguntaI = estadofallada;
					numerofallos++;
				}
			}
		}

		System.out.println(pregunta_o);
		respuesta = teclado.nextLine();
		if (estadopreguntaA == estadosincontestar) {
			if (respuesta.equalsIgnoreCase(pasapalabra)) { // <--------- hacer constante
				System.out.println("siguente pregunta");
			} else {
				if (respuesta.equalsIgnoreCase(respuesta_o)) {
					System.out.println("la neta guey si es");
					estadopreguntaO = estadoacertada;
					numeroaciertos++;
				} else {
					System.out.println("esta mal weey");
					estadopreguntaO = estadofallada;
					numerofallos++;
				}
			}
		}

		System.out.println(pregunta_u);
		respuesta = teclado.nextLine();
		if (estadopreguntaA == estadosincontestar) {
			if (respuesta.equalsIgnoreCase(pasapalabra)) { // <--------- hacer constante
				System.out.println("siguente pregunta");
			} else {
				if (respuesta.equalsIgnoreCase(respuesta_u)) {
					System.out.println("la neta guey si es");
					estadopreguntaU = estadoacertada;
					numeroaciertos = numeroaciertos + 1;
				} else {
					System.out.println("esta mal weey");
					estadopreguntaU = estadofallada;
					numerofallos = numerofallos + 1;
				}
			}
			
			
		
			
		} while ( estadopreguntaA == estadosincontestar || estadopreguntaE == estadosincontestar ||
				estadopreguntaI == estadosincontestar || estadopreguntaO == estadosincontestar || estadopreguntaU == estadosincontestar);   //

		System.out.println( "has acertado" + numeroaciertos + "y has fallado" + numerofallos);
		
		
	}

}
