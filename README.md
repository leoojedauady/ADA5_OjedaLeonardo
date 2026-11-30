Construcción de Software - Actividad de Aprendizaje 5 - Leonardo Ojeda Vales

# GestorInventario v1.1

## Cambios en esta versión
- Corregido: `calcularPrecioFinal` ahora rechaza descuentos fuera de 0–100%.
- Corregido: `hayStockSuficiente` acepta pedidos iguales al stock disponible (`>=`).
- Corregido: `generarCodigoLote` devuelve `null` con números de lote cero o negativos.
- Agregadas 16 pruebas unitarias con JUnit 5 (`src/test/java`).
- Agregada documentación Javadoc; HTML generado en `docs/`.