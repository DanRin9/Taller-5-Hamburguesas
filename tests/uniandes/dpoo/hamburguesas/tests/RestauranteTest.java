package uniandes.dpoo.hamburguesas.tests;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import uniandes.dpoo.hamburguesas.excepciones.HamburguesaException;
import uniandes.dpoo.hamburguesas.excepciones.NoHayPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.excepciones.YaHayUnPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.Restaurante;

public class RestauranteTest {
	 public Restaurante restaurante;
	 
		@TempDir
		File tempDir;
		@TempDir
		File tempDir2;
		
		@TempDir
		File TempDir3;
		

	 
	 @BeforeEach
	 void setUp() {
		 restaurante = new Restaurante();
		 
	 }
	 @AfterEach
	 void tearDown() {
		 	restaurante = null;
	 }
	 
	 
	@Test
	 void testIniciarPedido() {
		 try {
			restaurante.iniciarPedido("LAURA", "Cra 42 # 11-09");
			assertNotNull(restaurante.getPedidoEnCurso());
			assertEquals("LAURA",restaurante.getPedidoEnCurso().getNombreCliente(), "el nombre del cliente enel pedido en curso no es el correcto");
		 }
		 catch (YaHayUnPedidoEnCursoException e) {
			e.printStackTrace();
		 }
		 
	 }
	 
	 @Test
	 void testCerrarYGuardarPedido() throws YaHayUnPedidoEnCursoException, NoHayPedidoEnCursoException, IOException{
		 restaurante.iniciarPedido("LAURA", "Cra 42 # 11-09");
		 
		 restaurante.getPedidoEnCurso().agregarProducto(new ProductoMenu("papas medianas", 5500));
		 restaurante.cerrarYGuardarPedido();
		 
		 assertNull(restaurante.getPedidoEnCurso());
	 }
	 
	 @Test
	 void testCargarMenu() throws IOException, NumberFormatException, HamburguesaException{
		 File archivoMenu = new File(tempDir,"Menu.txt");
		 FileWriter writer = new FileWriter(archivoMenu);
		 writer.write("corral;14000\n");
		 writer.write("corral queso;16000\n");
		 writer.write("papas medianas;5500\n");
		 writer.write("gaseosa;5000");

		 writer.close();
		 
		 File ArchivoIngredientes = new File(tempDir2, "Ingredientes.txt");
		 FileWriter writer2 = new FileWriter(ArchivoIngredientes);
		 writer2.write("lechuga;1000\n");
		 writer2.write("queso mozzarella;2500");

		 writer2.close();
		 File ArchivoCombos = new File(TempDir3, "Combos.txt");
		 FileWriter writer3 = new FileWriter(ArchivoCombos);
		 writer3.write("combo corral;10%;corral;papas medianas;gaseosa\n");
		 writer3.write("combo corral queso;10%;corral queso;papas medianas;gaseosa");
		 writer3.close();
		 
		 
		 restaurante.cargarInformacionRestaurante(ArchivoIngredientes, archivoMenu, ArchivoCombos);
	 
		 assertEquals(4,restaurante.getMenuBase().size(),"Los productosMenu no se cargaron correctamente");
		 assertEquals(2,restaurante.getIngredientes().size(),"Los Ingedientes no se cargaron correctamente");
		 assertEquals(2,restaurante.getMenuCombos().size(),"Los productosMenu no se cargaron correctamente");
		 
	 
	 }
	 

	 
	 
	 @Test
	 void testGetPedidos() {
		 assertEquals(0,restaurante.getPedidos().size());
	 }
	 
	 
	 
		@Test
		void testCerrarYGuardarPedidoSinPedidoEnCurso() {
			assertThrows(NoHayPedidoEnCursoException.class, () -> {restaurante.cerrarYGuardarPedido();});
		}
		
		@Test
		void testIniciarPedidoCuandoYaHayUnoEnCurso() throws YaHayUnPedidoEnCursoException {
		    restaurante.iniciarPedido("MATEO", "Modulo 3");
		    assertThrows(YaHayUnPedidoEnCursoException.class, () -> {
		        restaurante.iniciarPedido("ANDREA", "Pasillo 5");
		    });
		}
		@Test
		void testCargarIngredientesRepetidos() throws Exception {
		    File archivoIngredientes = new File(tempDir, "ingredientes.txt");
		    FileWriter writer = new FileWriter(archivoIngredientes);
		    writer.write("lechuga;1000\n");
		    writer.write("lechuga;1000"); 
		    writer.close();

		    assertThrows(uniandes.dpoo.hamburguesas.excepciones.IngredienteRepetidoException.class, () -> {
		        restaurante.cargarInformacionRestaurante(archivoIngredientes, new File("menu.txt"), new File("combos.txt"));});
		}
		
		
		@Test
		void testCargarComboConProductoFaltante() throws Exception {
		    File archivoMenu = new File(tempDir, "menu.txt");
		    FileWriter writer = new FileWriter(archivoMenu);
		    writer.write("corral;14000\n");
		    writer.close();

		    File ArchivoIngredientes = new File(tempDir2, "ingredientes.txt");
		    new FileWriter(ArchivoIngredientes).close();
		    
		    File archivoCombos = new File(TempDir3, "combos.txt");
		    FileWriter writer3 = new FileWriter(archivoCombos);
		    writer3.write("combo corral queso;10%;corral queso;papas medianas;gaseosa"); 
		    writer3.close();

		    assertThrows(uniandes.dpoo.hamburguesas.excepciones.ProductoFaltanteException.class, () -> {
		        restaurante.cargarInformacionRestaurante(ArchivoIngredientes, archivoMenu, archivoCombos);
		    });
		}
		@Test
		void testCargarComboConRepeticion() throws Exception {
		    File archivoMenu = new File(tempDir, "menu.txt");
		    FileWriter writer = new FileWriter(archivoMenu);
		    writer.write("corral;14000\n");
		    writer.write("corral;14000\n");

		    writer.close();

			 File ArchivoIngredientes = new File(tempDir2, "Ingredientes.txt");
			 FileWriter writer2 = new FileWriter(ArchivoIngredientes);
			 writer2.write("tomate;1000\n");
			 writer2.write("tomate;1000");
			 writer2.write("tomate;1000");

			 
		    File archivoCombos = new File(TempDir3, "combos.txt");
		    FileWriter writer3 = new FileWriter(archivoCombos);
		    writer3.write("combo corral;10%;corral;papas medianas;gaseosa"); 
		    writer3.write("combo corral;10%;corral;papas medianas;gaseosa"); 

		    writer3.close();

		    assertThrows(uniandes.dpoo.hamburguesas.excepciones.ProductoRepetidoException.class, () -> {
		        restaurante.cargarInformacionRestaurante(ArchivoIngredientes, archivoMenu, archivoCombos);
		    });
		}		



	 
}
