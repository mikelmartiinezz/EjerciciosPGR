package clases;

import java.util.HashMap;

public class SistemaAccesos {

	private HashMap<String, Tarjeta> tarjetas;

	public SistemaAccesos() {
		tarjetas = new HashMap<>();
	}

	// 1. Registrar o actualizar tarjeta
	public void registrarTarjeta(String codigo, String nombre, String departamento, int nivel) {

		Tarjeta tarjeta = new Tarjeta(codigo, nombre, departamento, nivel);
		tarjetas.put(codigo, tarjeta);

		System.out.println("Tarjeta registrada o actualizada correctamente.");
	}

	// 2. Verificar acceso
	public void verificarAcceso(String codigo, int nivelZona) {

		Tarjeta tarjeta = tarjetas.get(codigo);

		if (tarjeta == null) {
			System.out.println("Acceso denegado: tarjeta no registrada.");
		} else if (tarjeta.getNivelAcceso() >= nivelZona) {
			System.out.println("Acceso permitido.");
		} else {
			System.out.println("Acceso denegado: nivel insuficiente.");
		}
	}

	// 3. Revocar tarjeta
	public void revocarTarjeta(String codigo) {

		if (tarjetas.remove(codigo) != null) {
			System.out.println("Tarjeta eliminada correctamente.");
		} else {
			System.out.println("No existe ninguna tarjeta con ese código.");
		}
	}

	// 4. Mostrar todas las tarjetas
	public void mostrarTarjetas() {

		if (tarjetas.isEmpty()) {
			System.out.println("No hay tarjetas registradas.");
			return;
		}

		for (Tarjeta t : tarjetas.values()) {
			System.out.println(t);
		}
	}
}
