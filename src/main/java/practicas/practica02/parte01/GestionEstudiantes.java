package practicas.practica02.parte01;

import java.util.ArrayList;

import auxiliar.AVLTree;
import auxiliar.Format;


public class GestionEstudiantes {
    private final String centroId;
    private final AVLTree<Asignatura> asignaturasOfertadas;
    private final AVLTree<Estudiante> estudiantesMatriculados;

    public GestionEstudiantes(String centroId) {
    	//3 líneas
    	this.centroId = centroId;
    	this.asignaturasOfertadas = new AVLTree<>();
    	this.estudiantesMatriculados = new AVLTree<>();
    }

    public void clear() {
    	//1 for()
    	this.asignaturasOfertadas.clear();
    	for (Estudiante estudiante : this.estudiantesMatriculados) {
			estudiante.clear();
		}
    	this.estudiantesMatriculados.clear();
    }

    public void addAsignaturas(Asignatura... asignaturas) {
    	//1 for()
    	for (Asignatura asignatura : asignaturas) {
			if (asignatura != null) this.asignaturasOfertadas.add(new Asignatura(asignatura));
		}
    }

    public void addEstudiantes(Estudiante... estudiantes){
    	//1 for()
    	for (Estudiante estudiante : estudiantes) {
			if (estudiante != null) this.estudiantesMatriculados.add(estudiante);
		}
    }
    
    public int getNumAsignaturas() {
    	return this.asignaturasOfertadas.size();
    }
    
    public int getNumEstudiantes() {
    	return this.estudiantesMatriculados.size();
    }

    public void addMatricula(String estudianteId, String...asignaturasId) {
        Estudiante estudianteCurr = this.estudiantesMatriculados.find(new Estudiante(estudianteId));
        if (estudianteCurr == null) return;
        //1 for()
        for (String asignatura : asignaturasId) {
			Asignatura current = this.asignaturasOfertadas.find(new Asignatura(asignatura, 0));
			if (current == null) continue;
			estudianteCurr.addAsignaturas(current);
		}
    } 

    public boolean addNotas(String estudianteId, String asignaturaId, Double... notas){
        Estudiante estudianteCurr = this.estudiantesMatriculados.find(new Estudiante(estudianteId));
        if (estudianteCurr == null) return false;
        return estudianteCurr.addNotas(asignaturaId, notas);
    }

    private String computeNotaMedia(ArrayList<Double> arr) {
    	if (arr.isEmpty()) return "0.00";
    	double suma = .0;
    	for (Double item: arr) {
    		suma += item;
    	}
    	return Format.formatDouble(suma / arr.size());
    }
    
    public String getNotaMediaByEstudianteId(String estudianteId) {
        Estudiante estudianteCurr = this.estudiantesMatriculados.find(new Estudiante(estudianteId));
        if (estudianteCurr == null) return "0.00";
        //2 for() anidados
        ArrayList<Double> notas = new ArrayList<>();
        for (AsignaturaNotas asignaturaNotas : estudianteCurr) {
        	for (Double nota : asignaturaNotas) {
				notas.add(nota);
			}
        }
        return computeNotaMedia(notas);
    }

    public String getNotaMediaByEstudianteIdAsignaturaId(String estudianteId, String asignaturaId) {
       Estudiante estudianteCurr = this.estudiantesMatriculados.find(new Estudiante(estudianteId));
       if (estudianteCurr == null) return "0.00";
       ArrayList<Double> notas = new ArrayList<>();
       //1 for()
       //Asegura un coste O(log n + log m)
       for (Double nota : estudianteCurr.getNotas(asignaturaId)) {
    	   notas.add(nota);
       }
       return computeNotaMedia(notas);
    }

    public String getNotaMediaByAsignaturaId(String asignaturaId) {
        ArrayList<Double> notas = new ArrayList<>();
        //2 for() anidados
        for (Estudiante estudiante : this.estudiantesMatriculados) {
        	for (Double nota : estudiante.getNotas(asignaturaId)) {
				notas.add(nota);
			}
		}
        return computeNotaMedia(notas);
    }

    @Override
    public String toString() {
        return this.centroId;
    }
}