package practicas.practica02.parte01;

public class Asignatura implements Comparable<Asignatura>{
	private String asignaturaId;
    private int cuatrimestre;

    public Asignatura(String asignaturaId, int cuatrimestre) {
    	//Si asignaturaId es nula o formada por espacios en blanco, el identificador será sinNombre
    	//Cuidado con los espacios en blanco en los extremos y la diferencia entre mayúsculas y minúsculas (toLowerCase())
    	//Si el valor del parámetro cuatrimestre es menor que 1 o mayor que 8, se le asigna el valor 0, indicando que se trata de un cuatrimestre no válido
        //2 líneas
    	this.asignaturaId = (asignaturaId == null || asignaturaId.isBlank()) ? "sinNombre" : asignaturaId.trim().toLowerCase();
    	this.cuatrimestre = (cuatrimestre < 1 || cuatrimestre > 8) ? 0 : cuatrimestre;
    }

    public Asignatura(Asignatura asignatura) { //Constructor copia
    	this.asignaturaId = asignatura.asignaturaId;
    	this.cuatrimestre = asignatura.cuatrimestre;
    }
    
    //¿Por qué no tenemos constructor de búsqueda?
    //No existe una asignatura sin su cuatrimestre ni un cuatrimestre sin sus asignaturas
    
    public void setAsignaturaId(String asignaturaId) {
    	//Método peligroso (ver guion)
    	//Simplemente normalizamos el valor del atributo siguiendo el mismo criterio que el constructor
    	//1 línea
    	this.asignaturaId = (asignaturaId == null || asignaturaId.isBlank()) ? "sinNombre" : asignaturaId.trim().toLowerCase();
    }
    
    public void setCuatrimestre(int cuatrimestre) {
        this.cuatrimestre = cuatrimestre < 1  || cuatrimestre > 8 ? 0 : cuatrimestre;
    }
    
    @Override
    public String toString() {
        String cuatrimestre;
        switch (this.cuatrimestre) {
            case 1: cuatrimestre = "1º-1C"; break;
            case 2: cuatrimestre = "1º-2C"; break;
            case 3: cuatrimestre = "2º-1C"; break;
            case 4: cuatrimestre = "2º-2C"; break;
            case 5: cuatrimestre = "3º-1C"; break;
            case 6: cuatrimestre = "3º-2C"; break; 
            case 7: cuatrimestre = "4º-1C"; break;
            case 8: cuatrimestre = "4º-2C"; break;

            default: cuatrimestre = "?º-?C";
        }
        return asignaturaId + " (" + cuatrimestre + ")";
    }

    @Override
    public boolean equals(Object otro) { 
    	if (otro == null) return false;
        if (this == otro) return true;
        if (!(otro instanceof Asignatura)) return false;
        return this.compareTo((Asignatura)otro) == 0; //Coherencia con compareTo()
    }

    @Override
    public int compareTo(Asignatura other) {
    	//atributo clave: asignaturaId
    	//Orden: ascendente
        return this.asignaturaId.compareTo(other.asignaturaId);
    }
}