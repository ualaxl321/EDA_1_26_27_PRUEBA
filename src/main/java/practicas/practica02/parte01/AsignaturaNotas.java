package practicas.practica02.parte01;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

import auxiliar.Format;

public class AsignaturaNotas implements Comparable<AsignaturaNotas>, Iterable<Double> {
	private final Asignatura asignatura;
	private final ArrayList<Double> notas;	
	
	public AsignaturaNotas(Asignatura asignatura) {
		//Clonamos la asignatura referenciada por el parámetro asignatura
		//Inicializamos la estructura this.notas
		//2 líneas
		this.asignatura = new Asignatura(asignatura);
		this.notas = new ArrayList<>();
	}
	
	public AsignaturaNotas(String asignaturaId) { //Ahora sí tenemos el constructor de búsqueda...¿por qué? --> AsignaturaNotas se almacena en AVLTree
		this.asignatura = new Asignatura(asignaturaId, 0);
		this.notas = null;
	}
	
	public void addNotas(Double...notas) {
		if (this.notas == null) return;
		//1 for()
		for (Double nota : notas) {
			if (nota != null) this.notas.add(nota);
		}
	}
	
	public String getNotaMax() {
		if (this.notas == null || this.notas.isEmpty()) return "0.00";
		//Hacemos uso de Format.formatDouble() definido en la clase Format perteneciente al paquete auxiliar
		//0 for()
		//1 única línea
		return Format.formatDouble(Collections.max(this.notas));
	}

	public String getNotaMin() {
		if (this.notas == null || this.notas.isEmpty()) return "0.00";
		return Format.formatDouble(Collections.min(this.notas));
	}
	
	public void clear() {
		if (this.notas == null) return;
		this.notas.clear();
	}
	
	@Override
	public String toString() {
		return asignatura + " --> [" + this.getNotaMin() + ", " + this.getNotaMax() + "]";
	}
	
	@Override
	public boolean equals(Object otro) { //El árbol...¿necesita este método?
		if (otro == null) return false;
        if (this == otro) return true;
        if (!(otro instanceof AsignaturaNotas)) return false;
		return this.compareTo((AsignaturaNotas)otro) == 0;
	}

	@Override
	public int compareTo(AsignaturaNotas otra) {
		//clave: atributo this.asignatura
		//orden: ascendente
		return this.asignatura.compareTo(otra.asignatura);
	}

	@Override
	public Iterator<Double> iterator() {
		//2 líneas
		if (this.notas == null) return Collections.emptyIterator();
		return this.notas.iterator();
	}
}
