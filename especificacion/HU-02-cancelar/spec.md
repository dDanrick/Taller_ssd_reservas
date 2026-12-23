# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva que hice **para** no ocupar un laboratorio que ya no voy a usar.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado un estudiante que tiene una reserva, cuando la cancela con al menos 1 hora de anticipación al inicio (exactamente 1 hora antes sí se puede), entonces la reserva se elimina, el laboratorio queda libre en ese horario y la reserva deja de contar para el límite del estudiante.
- **CA-07 · Cancelación tardía.** Dado un estudiante que tiene una reserva, cuando intenta cancelarla con menos de 1 hora de anticipación al inicio, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».
- **CA-08 · Reserva de otra persona.** Dado una reserva hecha por un estudiante, cuando otro estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «Solo quien hizo la reserva puede cancelarla».
- **CA-09 · Reserva inexistente.** Dado un número de reserva que no existe, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe».

## Fuera de alcance

- Cambiar la fecha o la hora de una reserva.
