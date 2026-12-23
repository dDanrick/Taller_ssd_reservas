# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva que hice **para** no ocupar un laboratorio que ya no voy a usar.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado un estudiante que tiene una reserva, cuando la cancela con la anticipación mínima, entonces la reserva se elimina.
  [NECESITA ACLARACIÓN: ¿con cuánta anticipación mínima se puede cancelar una reserva?]
  [NECESITA ACLARACIÓN: después de cancelar, ¿qué pasa con el laboratorio y con el límite de reservas del estudiante?]
- **CA-07 · Cancelación tardía.** Dado un estudiante que tiene una reserva, cuando intenta cancelarla con menos de la anticipación mínima, entonces el sistema rechaza la cancelación con el mensaje «[COMPLETAR]».
- **CA-08 · Reserva de otra persona.** Dado una reserva hecha por un estudiante, cuando otro estudiante intenta cancelarla, entonces [COMPLETAR].
  [NECESITA ACLARACIÓN: ¿puede un estudiante cancelar la reserva de otro? ¿Qué mensaje se muestra?]
- **CA-09 · Reserva inexistente.** Dado un número de reserva que no existe, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «[COMPLETAR]».

## Fuera de alcance

- Cambiar la fecha o la hora de una reserva.
