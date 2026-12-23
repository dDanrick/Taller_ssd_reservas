# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)`.
- Cómo se obtiene la hora actual (ver principio 6 de la constitución): se recibe en el parámetro `ahora`; el método no llama a `LocalDateTime.now()`.
- Qué excepción se lanza en cada criterio de rechazo: dato inválido (CA-09) lanza `IllegalArgumentException`; conflictos con el estado del sistema (CA-07, CA-08) lanzan `IllegalStateException`.
- Orden de las validaciones: primero que la reserva exista (CA-09), luego que sea del estudiante (CA-08) y al final la anticipación (CA-07).
- Constante `HORAS_MINIMAS_PARA_CANCELAR` para no repetir números en el código.

## Pruebas

- Archivo de pruebas: `src/test/java/reservas/CancelarTest.java`, al menos una prueba por criterio.
