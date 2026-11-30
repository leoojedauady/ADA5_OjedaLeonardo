/**
 * Reglas de negocio del módulo de inventario: cálculo del precio de venta,
 * validación de existencias antes de surtir un pedido y generación de
 * códigos de lote.
 *
 * <p>La clase no guarda estado; cada método depende solo de sus argumentos,
 * por lo que una misma instancia puede reutilizarse sin efectos secundarios.</p>
 *
 * <p>Cambios de la versión 1.1: el porcentaje de descuento debe estar entre
 * 0 y 100, un pedido que consume exactamente el stock disponible se considera
 * surtible, y los números de lote deben ser positivos.</p>
 *
 * @author Leonardo Ojeda Vales
 * @version 1.1
 */
public class GestorInventario {

    /**
     * Crea un gestor listo para usarse. No recibe configuración porque todas
     * las reglas de negocio dependen únicamente de los datos de cada operación.
     */
    public GestorInventario() {
        // Sin estado que inicializar.
    }

    /**
     * Calcula lo que paga el cliente tras aplicar el descuento de la venta y,
     * si corresponde, la bonificación por cliente frecuente.
     *
     * <p>La bonificación del 5% se aplica sobre el precio ya descontado, no
     * sobre el precio base, para que ambos descuentos no se sumen y el
     * resultado nunca sea menor que cero.</p>
     *
     * @param precioBase          precio de lista del producto; debe ser cero o positivo
     * @param porcentajeDescuento descuento de la venta expresado de 0 a 100
     *                            (por ejemplo, 15 equivale a 15%)
     * @param esClienteFrecuente  {@code true} si el cliente tiene derecho a la
     *                            bonificación adicional del 5%
     * @return el precio final a cobrar, siempre entre 0 y {@code precioBase}
     * @throws IllegalArgumentException si {@code precioBase} es negativo o si
     *                                  {@code porcentajeDescuento} está fuera
     *                                  del rango de 0 a 100, porque un descuento
     *                                  así encarecería el producto o dejaría un
     *                                  precio negativo
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Indica si un pedido puede surtirse con las existencias actuales.
     *
     * <p>Un pedido que consume exactamente todo el stock sí es surtible. Un stock
     * negativo indica un registro inconsistente y una cantidad de cero o menos no
     * es un pedido real, así que en ambos casos se rechaza en lugar de lanzar una
     * excepción, para que quien llama solo tenga que revisar un booleano.</p>
     *
     * @param stockActual        unidades disponibles en el almacén
     * @param cantidadSolicitada unidades que pide el cliente; debe ser mayor que cero
     * @return {@code true} si el stock cubre el pedido completo;
     *         {@code false} si no alcanza o si alguno de los datos no es válido
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Construye el identificador de un lote con el formato {@code CATEGORIA-NUMERO},
     * por ejemplo {@code ELECTRONICA-7}.
     *
     * <p>La categoría se normaliza (sin espacios al inicio o al final y en
     * mayúsculas) para que una misma categoría capturada de formas distintas
     * produzca siempre el mismo código. La numeración de lotes empieza en 1.</p>
     *
     * @param categoria nombre de la categoría del producto; no puede ser nulo ni
     *                  estar vacío
     * @param numero    consecutivo del lote dentro de su categoría; debe ser mayor
     *                  que cero
     * @return el código de lote normalizado, o {@code null} si la categoría es
     *         nula o vacía o si el número no es positivo
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank() || numero <= 0) {
            return null;
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}
