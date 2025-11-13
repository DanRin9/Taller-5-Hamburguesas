package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest {

	
		private ProductoMenu producto;
		
		
	@BeforeEach
	void setup() throws Exception{
		producto =  new ProductoMenu("corral pollo", 15000);
	}
	
	@AfterEach
	void tearDown() throws Exception{
		this.producto = null;
	}
	
	@Test
	void testGetName() {
		assertEquals("corral pollo", producto.getNombre(),"El nombre del producto dentro del menu es incorrecto");
		
	}
	
	@Test
	void testGetPrecio() {
		assertEquals(15000, producto.getPrecio(), "El precio obtenido fue incorrecto");
	}
	
    @Test
    void testGenerarTextoFactura() {
        StringBuffer sb = new StringBuffer();
        sb.append("corral pollo\n");
        sb.append("            15000\n");

        assertEquals(sb.toString(), producto.generarTextoFactura(),"El texto generado no es correspondiente");
    }
	
}
