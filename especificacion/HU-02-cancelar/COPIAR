# HU-01 · Reservar un laboratorio

**Como** estudiante **quiero** reservar un laboratorio de computación por 1 o 2 horas **para** tener un equipo asegurado cuando necesito practicar.

## Criterios de aceptación

- **CA-01 · Reserva válida.** Dado un laboratorio libre, cuando un estudiante lo reserva por 1 o 2 horas dentro del horario, entonces la reserva queda registrada a su nombre con un número único y el laboratorio deja de estar libre en ese horario.
- **CA-02 · Duración no permitida.** Dado cualquier laboratorio, cuando un estudiante intenta reservar por menos de 1 hora o más de 2 horas, entonces el sistema rechaza la reserva con el mensaje «La reserva debe durar 1 o 2 horas».
- **CA-03 · Fuera de horario.** Dado el horario de atención de 07:00 a 21:00, cuando una reserva empieza antes de las 07:00, no empieza en hora exacta o termina después de las 21:00, entonces el sistema la rechaza con el mensaje «Las reservas son en horas exactas entre las 07:00 y las 21:00».
- **CA-04 · Laboratorio ocupado.** Dado un laboratorio con una reserva, cuando otro estudiante intenta reservarlo en un horario que se cruza, entonces el sistema la rechaza con el mensaje «El laboratorio ya está reservado en ese horario».
- **CA-05 · Límite por estudiante.** Dado un estudiante que ya tiene 2 reservas, cuando intenta hacer una tercera, entonces el sistema la rechaza con el mensaje «Ya tienes el máximo de 2 reservas».

## Fuera de alcance

- Reservas recurrentes (todas las semanas).
- Reservas de docentes.

# Plan técnico · HU-01

## Decisiones

- Clase `Reserva` (objeto simple): número, estudiante, laboratorio, inicio y fin.
- Clase `ServicioReservas` con el método `public Reserva reservar(String estudiante, String laboratorio, LocalDateTime inicio, int horas)`.
- Las reservas se guardan en una lista en memoria (no hay base de datos en esta versión).
- Datos inválidos (CA-02, CA-03) lanzan `IllegalArgumentException`; conflictos con el estado del sistema (CA-04, CA-05) lanzan `IllegalStateException`.
- Constantes `HORA_APERTURA`, `HORA_CIERRE` y `MAX_RESERVAS_POR_ESTUDIANTE` para no repetir números en el código.

## Pruebas

- Archivo `src/test/java/reservas/ReservarTest.java`, una prueba por criterio (CA-03 tiene dos: antes de las 07:00 y después de las 21:00).



# Tareas · HU-01

- [x] T-01 · Crear la clase `Reserva`.
- [x] T-02 · Escribir las pruebas de CA-01 a CA-05 en `ReservarTest.java`.
- [x] T-03 · Implementar `reservar` validando CA-02 y CA-03.
- [x] T-04 · Agregar la validación de laboratorio ocupado (CA-04).
- [x] T-05 · Agregar el límite de reservas por estudiante (CA-05).
- [x] T-06 · Registrar la reserva con número único (CA-01).

