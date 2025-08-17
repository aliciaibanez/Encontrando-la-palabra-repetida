package palabra_repetida;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Actividad4009 {

	public String encontrarPalabraRepetida(ArrayList<String> palabras) {

		Set<String> palabrasRevisadas = new HashSet<>();

		if (palabras.isEmpty()) {
			return null;
		} else {

			for (String palabra : palabras) {
				if (palabrasRevisadas.contains(palabra)) {
					return palabra;
				} else {
					palabrasRevisadas.add(palabra);

				}
			}

		}
		return null;
	}
}
