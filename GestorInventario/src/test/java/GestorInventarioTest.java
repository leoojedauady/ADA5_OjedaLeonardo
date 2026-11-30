import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GestorInventarioTest {

    private static final double DELTA = 0.0001;

    // ---------- calcularPrecioFinal ----------

    @Test
    @DisplayName("Descuento de 0% sin cliente frecuente devuelve el precio base")
    void calcularPrecioFinal_descuentoCero_devuelvePrecioBase() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        double resultado = gestor.calcularPrecioFinal(100.0, 0.0, false);

        // Assert
        assertEquals(100.0, resultado, DELTA);
    }

    @Test
    @DisplayName("Descuento de 100% deja el precio en cero")
    void calcularPrecioFinal_descuentoCien_devuelveCero() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        double resultado = gestor.calcularPrecioFinal(250.0, 100.0, false);

        // Assert
        assertEquals(0.0, resultado, DELTA);
    }

    @Test
    @DisplayName("Cliente frecuente recibe 5% extra sobre el precio ya descontado")
    void calcularPrecioFinal_clienteFrecuente_aplicaDescuentoAdicional() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        double resultado = gestor.calcularPrecioFinal(100.0, 20.0, true);

        // Assert
        assertEquals(76.0, resultado, DELTA);
    }

    @Test
    @DisplayName("Precio base negativo lanza IllegalArgumentException")
    void calcularPrecioFinal_precioNegativo_lanzaExcepcion() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(-10.0, 10.0, false));
    }

    @Test
    @DisplayName("Descuento negativo lanza IllegalArgumentException")
    void calcularPrecioFinal_descuentoNegativo_lanzaExcepcion() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100.0, -15.0, false));
    }

    @Test
    @DisplayName("Descuento mayor a 100% lanza IllegalArgumentException")
    void calcularPrecioFinal_descuentoMayorACien_lanzaExcepcion() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100.0, 150.0, false));
    }

    // ---------- hayStockSuficiente ----------

    @Test
    @DisplayName("Stock mayor a lo solicitado es suficiente")
    void hayStockSuficiente_stockMayor_devuelveTrue() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        boolean resultado = gestor.hayStockSuficiente(10, 3);

        // Assert
        assertTrue(resultado);
    }

    @Test
    @DisplayName("Stock exactamente igual a lo solicitado es suficiente")
    void hayStockSuficiente_stockExacto_devuelveTrue() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        boolean resultado = gestor.hayStockSuficiente(5, 5);

        // Assert
        assertTrue(resultado);
    }

    @Test
    @DisplayName("Stock menor a lo solicitado no es suficiente")
    void hayStockSuficiente_stockMenor_devuelveFalse() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        boolean resultado = gestor.hayStockSuficiente(2, 8);

        // Assert
        assertFalse(resultado);
    }

    @Test
    @DisplayName("Solicitar cero unidades no es un pedido válido")
    void hayStockSuficiente_cantidadCero_devuelveFalse() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        boolean resultado = gestor.hayStockSuficiente(10, 0);

        // Assert
        assertFalse(resultado);
    }

    @Test
    @DisplayName("Stock negativo nunca es suficiente")
    void hayStockSuficiente_stockNegativo_devuelveFalse() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        boolean resultado = gestor.hayStockSuficiente(-1, 1);

        // Assert
        assertFalse(resultado);
    }

    // ---------- generarCodigoLote ----------

    @Test
    @DisplayName("Genera el código en mayúsculas, sin espacios y con guion")
    void generarCodigoLote_datosValidos_devuelveCodigoFormateado() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        String resultado = gestor.generarCodigoLote("  electronica ", 7);

        // Assert
        assertEquals("ELECTRONICA-7", resultado);
    }

    @Test
    @DisplayName("Categoría nula devuelve null")
    void generarCodigoLote_categoriaNula_devuelveNull() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        String resultado = gestor.generarCodigoLote(null, 7);

        // Assert
        assertNull(resultado);
    }

    @Test
    @DisplayName("Categoría vacía o con solo espacios devuelve null")
    void generarCodigoLote_categoriaVacia_devuelveNull() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        String resultado = gestor.generarCodigoLote("   ", 7);

        // Assert
        assertNull(resultado);
    }

    @Test
    @DisplayName("Número de lote cero devuelve null")
    void generarCodigoLote_numeroCero_devuelveNull() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        String resultado = gestor.generarCodigoLote("ROPA", 0);

        // Assert
        assertNull(resultado);
    }

    @Test
    @DisplayName("Número de lote negativo devuelve null")
    void generarCodigoLote_numeroNegativo_devuelveNull() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        String resultado = gestor.generarCodigoLote("ROPA", -3);

        // Assert
        assertNull(resultado);
    }
}
