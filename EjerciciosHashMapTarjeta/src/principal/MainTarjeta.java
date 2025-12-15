package principal;

import clases.SistemaAccesos;
import utilidades.Util;

public class MainTarjeta {

	public static void main(String[] args) {

		SistemaAccesos sistema = new SistemaAccesos();
		int opcion;

		do {

			System.out.println("\n--- SISTEMA DE CONTROL DE ACCESOS RFID ---");
			System.out.println("1. Registrar / Actualizar tarjeta");
			System.out.println("2. Verificar acceso");
			System.out.println("3. Revocar tarjeta");
			System.out.println("4. Mostrar tarjetas");
			System.out.println("0. Salir");

			opcion = Util.leerInt(0, 4, "Elige una opción:");

			switch (opcion) {

				case 1:
					String codigo = Util.introducirCadena("Código RFID:");
					String nombre = Util.introducirCadena("Nombre del empleado:");
					String departamento = Util.introducirCadena("Departamento:");
					int nivel = Util.leerInt(1, 5, "Nivel de acceso (1-5):");

					sistema.registrarTarjeta(codigo, nombre, departamento, nivel);
					break;

				case 2:
					String codAcceso = Util.introducirCadena("Código RFID:");
					int nivelZona = Util.leerInt(1, 5, "Nivel requerido de la zona (1-5):");

					sistema.verificarAcceso(codAcceso, nivelZona);
					break;

				case 3:
					String codEliminar = Util.introducirCadena("Código RFID a revocar:");
					sistema.revocarTarjeta(codEliminar);
					break;

				case 4:
					sistema.mostrarTarjetas();
					break;

				case 0:
					System.out.println("Saliendo del sistema...");
					break;
			}

		} while (opcion != 0);
	}
}

