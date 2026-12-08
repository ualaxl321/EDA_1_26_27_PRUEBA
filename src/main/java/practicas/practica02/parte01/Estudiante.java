package practicas.practica02.parte01;

import java.util.Collections;
import java.util.Iterator;

import auxiliar.AVLTree;
import auxiliar.Format;

public class Estudiante implements Comparable<Estudiante>, Iterable<AsignaturaNotas>{
    private final String estudianteId; //Atributo clave 
    private final AVLTree<AsignaturaNotas> matricula;

    public Estudiante(String estudianteId) {
    	//2 líneas
    	this.estudianteId = (estudianteId == null || estudianteId.isBlank()) ? "sinNombre" : estudianteId.trim().toLowerCase();
    	this.matricula = new AVLTree<>();
    }

    public void addAsignaturas(Asignatura... asignaturas) {
    	//1 único for()
    	for (Asignatura asignatura : asignaturas) {
			this.matricula.add(new AsignaturaNotas(asignatura));
		}
    }

    public int getNumAsignaturas() {
    	return this.matricula.size();
    }
    
    public String getNotaMax() {
    	double max = Double.NEGATIVE_INFINITY;
    	//1 for()
    	//Hacemos uso de Math.max()
    	for (AsignaturaNotas asignaturaNotas : matricula) {
			max = Math.max(max, Double.parseDouble(asignaturaNotas.getNotaMax()));
		}
    	
    	return Format.formatDouble(max);
    }
    
    public String getNotaMin() {
    	double min = Double.MAX_VALUE;
    	//1 for()
    	//Hacemos uso de Math.min()
    	for (AsignaturaNotas asignaturaNotas : matricula) {
			min = Math.min(min, Double.parseDouble(asignaturaNotas.getNotaMin()));
		}
    	
    	return Format.formatDouble(min);
    }
    
    public boolean addNotas(String asignaturaId, Double... notas) {
    	//0 for()
    	//Si no existe la asignatura, se devuelve false; true en caso contrario
    	//3 líneas
    	AsignaturaNotas current = this.matricula.find(new AsignaturaNotas(asignaturaId));
    	if (current == null) return false;
    	current.addNotas(notas);
    	
        return true;
    }

    public Iterable<Double> getNotas(String asignaturaId){
    	//Este es el método más interesante de la clase Estudiante
    	//Si no sabes su función, vuelve a leer el guion
    	//buscamos el objeto AsignaturaNotas con identificador igual a asignaturaId y devolvemos una referencia a él. Su clase implementa Iterate<Double>
    	//Con esto decimos que getNotas() devuelve algo que se puede recorrer cuyos elementos son de tipo Double.
    	//Podría ser cualquier clase que implemente Iterate<Double> (AsignaturaNotas, ArrayList<Double>, LinkedList<Double o ...)
    	//Al cliente solo le damos acceso al recorrido, no a la estructura interna.
    	//Argumento principal: privacidad (ocultación de la información
    	AsignaturaNotas current = this.matricula.find(new AsignaturaNotas(asignaturaId));
    	return current == null ? Collections.emptyList() : current;
    }

    public void clear() {
    	//1 for()
    	for (AsignaturaNotas asignaturaNotas : matricula) {
			asignaturaNotas.clear();
		}
    	this.matricula.clear();
    }

    @Override
    public String toString() {
    	//0 asignaturas
    	//1 asignatura
    	//x asignaturas, con x > 1
        return estudianteId + ", " + getNumAsignaturas() + ((getNumAsignaturas() == 1) ? " asignatura" : " asignaturas");
    }

    @Override
    public boolean equals(Object otro) {
    	if (otro == null) return false;
        if (this == otro) return true;
        if (!(otro instanceof Estudiante)) return false;
    	return this.compareTo((Estudiante)otro) == 0;
    }
    
    @Override
    public int compareTo(Estudiante other) {
    	//Clave: estudianteId
    	//orden: ascendente
        return this.estudianteId.compareTo(other.estudianteId);
    }

	@Override
	public Iterator<AsignaturaNotas> iterator() {
		//¿Es necesario comprobar si this.matricula es igual a null? --> No, no es necesario, nunca puede ser null
		return this.matricula.iterator();
	}
}