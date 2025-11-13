package uniandes.dpoo.hamburguesas.tests;

import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.Ingrediente;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ComboTest {

	private Combo combo;
	
	@BeforeEach
	void setUp() throws Exception{
		ArrayList<ProductoMenu> items = new ArrayList<ProductoMenu>();
		items.add(new ProductoMenu("corral", 14000));
		items.add(new ProductoMenu("papas medianas", 5500));
		items.add(new ProductoMenu("gaseosa", 5000));
		
		
		combo = new Combo("combo corral", 0.10,items);
		
	}
	
	@AfterEach
	void tearDown() throws Exception{
		combo = null;
	}
	
	@Test
	void testGetNombre() {
		assertEquals("combo corral", combo.getNombre(), "El nombre del combo creado no es el correcto");
		
	}
	
	
	@Test
	void testGetPrecio() {
		assertEquals(22050,combo.getPrecio(),"El precio del combo no es correcto");
		
	}
	@Test
	void testGenerarTextoFactura () {
	String texto = combo.generarTextoFactura();
	for (ProductoMenu item : combo.getProductos()) {
		assertTrue(texto.contains(item.getNombre()));
		assertTrue(texto.contains(String.valueOf(item.getPrecio())));
		
	}
}
	}
