package practicas.practica02.parte02;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.ArrayList;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import auxiliar.AVLTree;
import auxiliar.Par;


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class Practica02Parte02JUnit6 {
	@Test
	@Order(0)
	public void test00() { 
		GestionEstados gestion = new GestionEstados();
		gestion.add("GilGutierrezFranciscoEDA12027", "2026-09-30 03:15", "PENDIENTE");
		gestion.add("RuizCastilloMarcosEDA12027", "2026-09-30 03:16", "PENDIENTE");
		gestion.add("NavarroSerranoIreneEDA12027", "2026-09-30 04:15", "ERROR");
		gestion.add("DelgadoOrtegaPabloEDA12027", "2026-09-30 05:15", "PENDIENTE");
		gestion.add("DelgadoOrtegaPabloEDA12027", "2026-10-01 03:23", "PENDIENTE");
		gestion.add("HerreroMolinaSaraEDA12027", "2026-10-01 13:15", "PENDIENTE");
		gestion.add("CarrascoPenaDavidEDA12027", "2026-10-01 23:15", "PENDIENTE");
		gestion.add("IglesiasRamosAlbaEDA12027", "2026-10-01 10:25", "ERROR");
		gestion.add("SuarezBlancoHugoEDA12027", "2026-10-01 04:15", "PENDIENTE");
		gestion.add("GilGutierrezFranciscoEDA12027", "2026-10-02 13:13", "OK");
		gestion.add("RuizCastilloMarcosEDA12027", "2026-10-02 15:15", "OK");
		gestion.add("CortesMarinNereaEDA12027", "2026-10-02 23:23", "PENDIENTE");
		gestion.add("PradoVegaIvanEDA12027", "2026-10-02 03:15", "PENDIENTE");
		gestion.add("LozanoGilCarlaEDA12027", "2026-10-02 03:16", "ERROR");
		gestion.add("HerreroMolinaSaraEDA12027", "2026-10-03 03:15", "OK");
		gestion.add("CarrascoPenaDavidEDA12027", "2026-10-03 03:16", "OK");
		gestion.add("FuentesRiosAdrianEDA12027", "2026-10-03 04:15", "PENDIENTE");
		gestion.add("BenitoCruzMiriamEDA12027", "2026-10-03 05:10", "ERROR");
		gestion.add("RojasPazLeonEDA12027", "2026-10-03 03:29", "PENDIENTE");
		gestion.add("PradoVegaIvanEDA12027", "2026-10-04 03:19", "OK");
		
		
		//Método getEstadoByRepoId()
		assertEquals("03-10-2026 05:10 --> ERROR\n", gestion.getEstadoByRepoId("BenitoCruzMiriamEDA12027"));
		assertEquals("01-10-2026 23:15 --> PENDIENTE\n03-10-2026 03:16 --> OK\n", gestion.getEstadoByRepoId("CarrascoPenaDavidEDA12027"));
		assertEquals("30-09-2026 05:15 --> PENDIENTE\n01-10-2026 03:23 --> PENDIENTE\n", gestion.getEstadoByRepoId("DelgadoOrtegaPabloEDA12027"));
		assertEquals("03-10-2026 03:29 --> PENDIENTE\n", gestion.getEstadoByRepoId("RojasPazLeonEDA12027"));
		assertNull(gestion.getEstadoByRepoId("DelgadoOrtegaPablaEDA12027"));

		//Método getRepoIdByLabel()
		assertEquals("[BenitoCruzMiriamEDA12027, IglesiasRamosAlbaEDA12027, LozanoGilCarlaEDA12027, NavarroSerranoIreneEDA12027]",
				       gestion.getRepoIdByLabel("ERROR").toString());
		assertEquals("[CortesMarinNereaEDA12027, DelgadoOrtegaPabloEDA12027, FuentesRiosAdrianEDA12027, RojasPazLeonEDA12027, SuarezBlancoHugoEDA12027]", 
				       gestion.getRepoIdByLabel("PENDIENTE").toString());
		assertEquals("[CarrascoPenaDavidEDA12027, GilGutierrezFranciscoEDA12027, HerreroMolinaSaraEDA12027, PradoVegaIvanEDA12027, RuizCastilloMarcosEDA12027]",
				       gestion.getRepoIdByLabel("OK").toString());
		
		//Método load()
		try {
			gestion.load("logi.txt");
			fail("Si el archivo no existe, se tiene que lanzar una excepción");
		}catch(Exception e) {
			assertEquals("Archivo no encontrado", e.getMessage());
		}
		gestion.load("log.txt");
		assertTrue(gestion.size() == 229);
		gestion.load("log.txt");
		assertTrue(gestion.size() == 229);
				
		assertTrue(gestion.getRepoIdByLabel("PENDIENTE").size() == 146); //146 = 18+20+43+38+27
		assertTrue(gestion.getRepoIdByLabel("OK").size() == 80);
		assertTrue(gestion.getRepoIdByLabel("ERROR").size() == 3); 

		//método getRezagados()
		ArrayList<Par<Integer, AVLTree<String>>> rezagados = gestion.getRezagados();
		assertTrue(rezagados.get(rezagados.indexOf(new Par<>(6, null))).getValue().size() == 18);
		assertTrue(rezagados.get(rezagados.indexOf(new Par<>(5, null))).getValue().size() == 20);
		assertTrue(rezagados.get(rezagados.indexOf(new Par<>(4, null))).getValue().size() == 43);
		assertTrue(rezagados.get(rezagados.indexOf(new Par<>(3, null))).getValue().size() == 38);
		assertTrue(rezagados.get(rezagados.indexOf(new Par<>(2, null))).getValue().size() == 27);
		assertTrue(rezagados.indexOf(new Par<>(7, null)) == -1);
		assertTrue(rezagados.indexOf(new Par<>(7, null)) == -1);
		
		ArrayList<String> rezagados6 = rezagados.getFirst().getValue().toArray();	
		assertEquals("AriasMedinaAronEDA12027", rezagados6.getFirst()); 
		assertEquals("SerranoMonteroQwilfishGardevoirEDA12027", rezagados6.getLast());
		
		ArrayList<String> rezagados2 = rezagados.getLast().getValue().toArray();
		assertEquals("AlonsoBenitezChinchouEDA12027", rezagados2.getFirst());
		assertEquals("TorresXatuEDA12027", rezagados2.getLast());
		
		//Terminamos limpiando datos
		rezagados6.clear();
		rezagados2.clear();
		for(var par: rezagados) {
			par.getValue().clear();
		}
		rezagados.clear();
		gestion.clear();
	}
}