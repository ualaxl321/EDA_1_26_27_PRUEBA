package practicas.practica02.parte01;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class Practica02Parte01JUnit6 {
	@Test
	@Order(0)
	public void test00() { //Clase Asignatura
		Asignatura asignatura01 = new Asignatura("EDA1", 3);
		Asignatura asignatura02 = new Asignatura(null, 9);
		Asignatura asignatura03 = new Asignatura("EDA1    ", 0);
		Asignatura asignatura04 = new Asignatura(null, 1);
		Asignatura asignatura05 = new Asignatura("", -1);
		Asignatura asignatura06 = new Asignatura("      ", -1);
		Asignatura asignatura07 = new Asignatura("DRA", 8);
		Asignatura asignatura08 = new Asignatura("   LPS", 7);
		Asignatura asignatura09 = new Asignatura("eDa2", 4);
		Asignatura asignatura10 = new Asignatura("IP", 1);
		Asignatura asignatura11 = new Asignatura("HMIS", 6);
		Asignatura asignatura12 = new Asignatura("MP", 2);
		Asignatura asignatura13 = new Asignatura("PSS", 4);
		Asignatura asignatura14 = new Asignatura("SsP", 5);
		Asignatura asignatura15 = new Asignatura("SSP", 4);
	
		assertEquals("eda1 (2º-1C)", asignatura01.toString());
		assertEquals("sinNombre (?º-?C)", asignatura02.toString());
		assertEquals("eda1 (?º-?C)", asignatura03.toString());
		assertEquals("sinNombre (1º-1C)", asignatura04.toString());
		assertEquals("sinNombre (?º-?C)", asignatura05.toString());
		assertEquals("sinNombre (?º-?C)", asignatura06.toString());
		assertEquals("dra (4º-2C)", asignatura07.toString());
		assertEquals("lps (4º-1C)", asignatura08.toString());
		assertEquals("eda2 (2º-2C)", asignatura09.toString());
		assertEquals("ip (1º-1C)", asignatura10.toString());
		assertEquals("hmis (3º-2C)", asignatura11.toString());
		assertEquals("mp (1º-2C)", asignatura12.toString());
		assertEquals("pss (2º-2C)", asignatura13.toString());
		assertEquals("ssp (3º-1C)", asignatura14.toString());
		assertEquals("ssp (2º-2C)", asignatura15.toString());
		
		assertEquals(asignatura14, asignatura15); //la clave es asignaturaId (el cuatrimestre no forma parte de la clave)
		assertEquals(asignatura15, new Asignatura("ssp", 14));
		assertEquals(new Asignatura("eda1", -1), new Asignatura("eDA1", 5));
		assertEquals(new Asignatura(null, 3), new Asignatura("   ", 3));	
		assertTrue(asignatura01.compareTo(asignatura13) < 0);
		assertTrue(asignatura12.compareTo(asignatura13) < 0);
		assertTrue(asignatura14.compareTo(asignatura12) > 0);
		assertTrue(asignatura14.compareTo(asignatura14) == 0);
		assertFalse(asignatura14.equals(null));
		assertTrue(asignatura14.equals(asignatura14));
		assertNotEquals(asignatura14, new Estudiante("idEstudiante"));
		assertEquals(asignatura14, new Asignatura("ssp", 8));
		assertNotEquals(asignatura14, new Asignatura("sps", 2));
	}

	@Test
	@Order(1)
	public void test01() { //Clase AsignaturaNotas
		Asignatura asignatura = new Asignatura("EDA1", 3);
		
		AsignaturaNotas asignaturaNotas01 = new AsignaturaNotas(asignatura);
		AsignaturaNotas asignaturaNotas02 = new AsignaturaNotas(asignatura);
		
		assertEquals("eda1 (2º-1C) --> [0.00, 0.00]",asignaturaNotas01.toString());
		assertEquals("eda1 (2º-1C) --> [0.00, 0.00]",asignaturaNotas01.toString());
		
		//Deciden cambiar el nombre de la asignatura
		asignatura.setAsignaturaId("Estructuras de datos");
		
		AsignaturaNotas asignaturaNotas03 = new AsignaturaNotas(asignatura);
		AsignaturaNotas asignaturaNotas04 = new AsignaturaNotas(asignatura);
		
		assertEquals("estructuras de datos (2º-1C) --> [0.00, 0.00]", asignaturaNotas03.toString());
		assertEquals("estructuras de datos (2º-1C) --> [0.00, 0.00]", asignaturaNotas04.toString());
		
		//Deciden cambiar cuatrimestre en el que se imparte la asignatura
		asignatura.setCuatrimestre(4);
		
		AsignaturaNotas asignaturaNotas05 = new AsignaturaNotas("EDA1");
		AsignaturaNotas asignaturaNotas06 = new AsignaturaNotas(asignatura);
		
		assertEquals("eda1 (?º-?C) --> [0.00, 0.00]", asignaturaNotas05.toString());
		assertEquals("estructuras de datos (2º-2C) --> [0.00, 0.00]", asignaturaNotas06.toString());
		
		asignatura.setCuatrimestre(12);
		AsignaturaNotas asignaturaNotas07 = new AsignaturaNotas(asignatura);
		assertEquals("estructuras de datos (?º-?C) --> [0.00, 0.00]", asignaturaNotas07.toString());

		asignatura.setCuatrimestre(-1);
		AsignaturaNotas asignaturaNotas08 = new AsignaturaNotas(asignatura);
		assertEquals("estructuras de datos (?º-?C) --> [0.00, 0.00]", asignaturaNotas08.toString());

		//Añadimos alguanas notas
		
		asignaturaNotas01.addNotas(3.0, null, 5.5, 6.7, 8.8, 10.0);
		asignaturaNotas02.addNotas(5.5, 5.5, 5.5, 5.5);
		asignaturaNotas03.addNotas(3.0, 5.0, 10.0);
		asignaturaNotas05.addNotas(null, null, 3.0, 3.0);
		asignaturaNotas06.addNotas(null, null, 3.0, 3.0);
		
		assertEquals("eda1 (2º-1C) --> [3.00, 10.00]", asignaturaNotas01.toString());
		assertEquals("eda1 (2º-1C) --> [5.50, 5.50]", asignaturaNotas02.toString());
		assertEquals("estructuras de datos (2º-1C) --> [3.00, 10.00]", asignaturaNotas03.toString());
		assertEquals("estructuras de datos (2º-1C) --> [0.00, 0.00]", asignaturaNotas04.toString());
		assertEquals("eda1 (?º-?C) --> [0.00, 0.00]", asignaturaNotas05.toString()); // ¿Por qué min y max es igual a 0.00? 
		assertEquals("estructuras de datos (2º-2C) --> [3.00, 3.00]", asignaturaNotas06.toString());
		
		//Compare & equals
		assertTrue(asignaturaNotas01.compareTo(asignaturaNotas02) == 0);
		assertEquals(asignaturaNotas01, asignaturaNotas02);
		assertNotEquals(asignaturaNotas01, new AsignaturaNotas("ADA"));
		assertTrue(asignaturaNotas01.compareTo(new AsignaturaNotas("EDA2")) < 0);
		assertTrue(asignaturaNotas01.compareTo(new AsignaturaNotas("ADA")) > 0);
		
		//clear()
		asignaturaNotas01.clear();
		asignaturaNotas02.clear();
		asignaturaNotas03.clear();
		asignaturaNotas04.clear();
		asignaturaNotas05.clear();
		asignaturaNotas06.clear();
		asignaturaNotas07.clear();
		asignaturaNotas08.clear();
		
		assertEquals("eda1 (2º-1C) --> [0.00, 0.00]", asignaturaNotas01.toString());
		assertEquals("eda1 (2º-1C) --> [0.00, 0.00]", asignaturaNotas02.toString());
		assertEquals("estructuras de datos (2º-1C) --> [0.00, 0.00]", asignaturaNotas03.toString());
		assertEquals("estructuras de datos (2º-1C) --> [0.00, 0.00]", asignaturaNotas04.toString());
		assertEquals("eda1 (?º-?C) --> [0.00, 0.00]", asignaturaNotas05.toString()); 
		assertEquals("estructuras de datos (2º-2C) --> [0.00, 0.00]", asignaturaNotas06.toString()); 
		assertEquals("estructuras de datos (?º-?C) --> [0.00, 0.00]", asignaturaNotas07.toString());
		assertEquals("estructuras de datos (?º-?C) --> [0.00, 0.00]", asignaturaNotas08.toString());
		
		//Antes de terminar, comprobamos que el iterador de AsignaturaNotas es correcto
		AsignaturaNotas asignatura09 = new AsignaturaNotas("EDA24");
		int cont = 0;
		Double suma = .0;
		for(var nota : asignatura09) {
			cont++;
			suma += nota;
		}
		assertTrue(cont == 0);
	}

	@Test
	@Order(2)
	public void test02() {
		Estudiante estudiante01 = new Estudiante("AdeLa   ");
		Estudiante estudiante02 = new Estudiante("    JUAn");
		
		estudiante01.addAsignaturas(new Asignatura("EDA1",3), new Asignatura("EDA2",4), new Asignatura("PSS",4), new Asignatura("PSS",4));
		estudiante02.addAsignaturas(new Asignatura("EDA1", 3));
		
		assertEquals("adela, 3 asignaturas", estudiante01.toString());
		assertEquals("juan, 1 asignatura", estudiante02.toString());
		
		assertEquals("0.00", estudiante01.getNotaMax()); //Como no tiene notas aún, su nota máxima va a ser 0.00
		assertEquals("0.00", estudiante01.getNotaMin()); //Como no tiene notas aún, su nota mínima va a ser 0.00
		
		assertTrue(estudiante01.addNotas("eda1",10., 5., 6.7, 9.3));
		assertFalse(estudiante01.addNotas("eda11",10.));
		assertTrue(estudiante01.addNotas("eda2", 6.6, 9.3, 5.5));
		assertTrue(estudiante01.addNotas("pss", 3.5, 7.8, null));
		assertTrue(estudiante02.addNotas("eda1", 8.9, 9.8, 7.7));
		
		assertEquals("10.00", estudiante01.getNotaMax());
		assertEquals("9.80", estudiante02.getNotaMax());
		assertEquals("3.50", estudiante01.getNotaMin());
		assertEquals("7.70", estudiante02.getNotaMin());
		

		//Método equals(). Aunque no hace falta, lo implementamos. Pero...¿por qué no hace falta?
		assertEquals(estudiante01, new Estudiante("AdELA"));
		assertNotEquals(estudiante01, estudiante02);
		
		//Limpiamos datos y comprobamos que todo está bien
		estudiante01.clear();
		estudiante02.clear();
		
		assertEquals("adela, 0 asignaturas", estudiante01.toString());
		assertEquals("juan, 0 asignaturas", estudiante02.toString());
		
	}

	@Test
	@Order(3)
	public void test03() {
		GestionEstudiantes gestion = new GestionEstudiantes("ESI");
		assertEquals("ESI", gestion.toString());
		
		gestion.addAsignaturas(new Asignatura("EDA1", 3), new Asignatura("EdA2", 4), new Asignatura("LPS", 7));
		gestion.addEstudiantes(new Estudiante("Leonor"), new Estudiante("Mariano"), new Estudiante("mariano"));
		
		assertTrue(gestion.getNumEstudiantes() == 2);
		assertTrue(gestion.getNumAsignaturas() == 3);
		
		gestion.addMatricula("Leonora", "eda1", "eda2"); //estudiante inexistente: no hace nada
		gestion.addMatricula("lEONOR", "EDA13", "EDA15"); //asignaturas no ofertadas: no hace nada
		gestion.addMatricula("Leonor", "eda1", "EdA2", "lps"); 
		gestion.addMatricula("maRiano", "eda1", "eda2");
		
		
		assertTrue(gestion.addNotas("Leonor", "eda1", 9.0, 9.0, 9., 9., 9.));
		assertTrue(gestion.addNotas("Leonor", "eda2", 8., 8., 8., 8.));
		assertTrue(gestion.addNotas("Leonor",  "lps", 5., 5., 5.));
		assertTrue(gestion.addNotas("mariano", "eda1", 5., 5., 5., 5., 5.));
		assertTrue(gestion.addNotas("mariano", "eda2", .9, .9, .9, .9));
		assertFalse(gestion.addNotas("mariana", "eda1", 3., 3.));
		assertFalse(gestion.addNotas("mariano", "eda11", 3., 3.));
		assertFalse(gestion.addNotas("leonor", "eda13", 3., 3.));
		
		assertEquals("0.00", gestion.getNotaMediaByEstudianteId("leonora"));
		assertEquals("0.00", gestion.getNotaMediaByEstudianteIdAsignaturaId("leonora", "eda1"));
		assertEquals("0.00", gestion.getNotaMediaByEstudianteIdAsignaturaId("leonor", "eda22"));
		assertEquals("0.00", gestion.getNotaMediaByEstudianteId("eda11"));

		assertEquals("7.67", gestion.getNotaMediaByEstudianteId("leonor"));
		assertEquals("9.00", gestion.getNotaMediaByEstudianteIdAsignaturaId("leonor", "eda1"));
		assertEquals("8.00", gestion.getNotaMediaByEstudianteIdAsignaturaId("leonor", "eda2"));
		assertEquals("5.00", gestion.getNotaMediaByEstudianteIdAsignaturaId("leonor", "lps"));
		assertEquals("3.18", gestion.getNotaMediaByEstudianteId("mariano"));
		assertEquals("5.00", gestion.getNotaMediaByEstudianteIdAsignaturaId("mariano", "eda1"));
		assertEquals("0.90", gestion.getNotaMediaByEstudianteIdAsignaturaId("mariano", "eda2"));
		assertEquals("7.00", gestion.getNotaMediaByAsignaturaId("eda1"));
		assertEquals("4.45", gestion.getNotaMediaByAsignaturaId("eda2"));
		assertEquals("5.00", gestion.getNotaMediaByAsignaturaId("lps"));
		
		gestion.clear();
		
		assertEquals("0.00", gestion.getNotaMediaByAsignaturaId("eda1"));
		assertEquals("0.00", gestion.getNotaMediaByAsignaturaId("eda2"));
		assertEquals("0.00", gestion.getNotaMediaByAsignaturaId("lps"));
	}
}