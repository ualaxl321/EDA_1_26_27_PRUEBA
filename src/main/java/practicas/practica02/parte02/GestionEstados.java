package practicas.practica02.parte02;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

import auxiliar.AVLTree;
import auxiliar.Format;
import auxiliar.Par;

public class GestionEstados {
	private final  AVLTree<Par<String, ArrayList<Par<String, String>>>> datos = new AVLTree<>();
	
	public void add(String repoId, String fecha, String estado) {
		Par<String, ArrayList<Par<String, String>>> parCurrent = this.datos.find(new Par<>(repoId, null));
		//Si parCurrent es nulo insertamos el par con clave repoId y como valor una referencia a un nuevo ArrayList<T>
		//1 if() sin else con 1 única instrucción dentro del if + 1 instrucción fuera del if
		if (parCurrent == null) datos.add(parCurrent = new Par<>(repoId, new ArrayList<>()));
		parCurrent.getValue().add(new Par<>(fecha, estado));
	}
	
	public String getEstadoByRepoId(String repoId){
		Par<String, ArrayList<Par<String, String>>> current = this.datos.find(new Par<>(repoId, null));
		if (current == null) return null; 
		StringBuilder result = new StringBuilder();
		//1 for()
		for (Par<String, String> par : current.getValue()) {
			result.append(Format.formatFechaHora(par.getKey())).append(" --> ").append(par.getValue()).append("\n");
		}
		return result.toString();
	}
	
	public AVLTree<String> getRepoIdByLabel(String label){
		AVLTree<String> result = new AVLTree<>();
		//1 for()
		for (Par<String, ArrayList<Par<String, String>>> par : this.datos) {
			ArrayList<Par<String, String>> historia = par.getValue();
			Par<String, String> estado = historia.get(historia.size()-1);
			if (estado.getValue().equals(label)) result.add(par.getKey());
		}
		return result;
	}
	
	public int size() {
		return this.datos.size();
	}
	
	public void clear() {
		//1 for()
		for (Par<String, ArrayList<Par<String, String>>> par : this.datos) {
			par.getValue().clear();
		}
		this.datos.clear();
	}
	
	public ArrayList<Par<Integer, AVLTree<String>>> getRezagados() {		
		ArrayList<Par<Integer, AVLTree<String>>> result = new ArrayList<>();
		//1 único for()
		//Ya sabes que para consultar el valor que está en la última posición del array --> arr.getLast()
		//La clave de result será el tamaño del array cuya última posición tiene como estado el valor PENDIENTE
		for (Par<String,ArrayList<Par<String,String>>> par : this.datos) {
			ArrayList<Par<String, String>> arr = par.getValue();
			Par<String, String> estado = arr.getLast();
			if (estado.getValue().equals("PENDIENTE")) {
				int numRegistros = arr.size();
				int pos = result.indexOf(new Par<>(numRegistros, null));
				if (pos == -1) {
					result.add(new Par<>(numRegistros, new AVLTree<>()));
					pos = result.size()-1;
				}
				Par<Integer, AVLTree<String>> grupo = result.get(pos);
				grupo.getValue().add(par.getKey());
			}
		}
		//Tenemos que ordenar el array, ¿verdad?
		result.sort(Comparator.reverseOrder());
		return result;
	}
	
	public void load(String fileName) {
		InputStream input = getClass().getResourceAsStream(fileName);
		if (input == null)	throw new RuntimeException("Archivo no encontrado");
		
		this.clear();
		Scanner scan = new Scanner(input);

		while(scan.hasNextLine()) {
			String line = scan.nextLine().trim();
			//Como siempre...ya sabes
			//Y, por supuesto, haz uso del método add(String, String, String)
			if (line.isEmpty() || line.startsWith("#")) continue;
			String[] items = line.split(",");
			if (items.length != 5) continue;
			String repoId = items[0].trim();
			String estado = items[2].trim();
			String fecha = items[4].trim();
			this.add(repoId, fecha, estado);
		}
		scan.close();
	}
	
	@Override
	public String toString() {
		return this.datos.toString();
	}
}