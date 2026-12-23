package reservas;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.time.LocalDateTime;

import org.junit.Test;

/** Pruebas de la HU-02 · Cancelar una reserva. */
public class CancelarTest {

    private final ServicioReservas servicio = new ServicioReservas();
    private final LocalDateTime jueves9am = LocalDateTime.of(2026, 12, 10, 9, 0);

    @Test
    public void cancelarConAnticipacionLiberaElLaboratorio() {
        // Verifica: CA-06
        Reserva r = servicio.reservar("ana", "LAB-1", jueves9am, 2);

        servicio.cancelar(r.getId(), "ana", jueves9am.minusHours(2));

        assertNull(servicio.buscar(r.getId()));
        assertTrue(servicio.estaLibre("LAB-1", jueves9am, jueves9am.plusHours(2)));
        assertTrue(servicio.reservasDe("ana").isEmpty());
    }

    @Test
    public void cancelarExactamenteUnaHoraAntesSePermite() {
        // Verifica: CA-06
        Reserva r = servicio.reservar("ana", "LAB-1", jueves9am, 1);

        servicio.cancelar(r.getId(), "ana", jueves9am.minusHours(1));

        assertNull(servicio.buscar(r.getId()));
    }

    @Test
    public void cancelarTardeSeRechaza() {
        // Verifica: CA-07
        Reserva r = servicio.reservar("ana", "LAB-1", jueves9am, 1);

        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> servicio.cancelar(r.getId(), "ana", jueves9am.minusMinutes(59)));

        assertEquals("Solo se puede cancelar con al menos 1 hora de anticipación", e.getMessage());
        assertNotNull(servicio.buscar(r.getId()));
    }

    @Test
    public void cancelarReservaDeOtroSeRechaza() {
        // Verifica: CA-08
        Reserva r = servicio.reservar("ana", "LAB-1", jueves9am, 1);

        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> servicio.cancelar(r.getId(), "luis", jueves9am.minusHours(2)));

        assertEquals("Solo quien hizo la reserva puede cancelarla", e.getMessage());
        assertNotNull(servicio.buscar(r.getId()));
    }

    @Test
    public void cancelarReservaInexistenteSeRechaza() {
        // Verifica: CA-09
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> servicio.cancelar(99, "ana", jueves9am.minusHours(2)));

        assertEquals("La reserva no existe", e.getMessage());
    }
}
