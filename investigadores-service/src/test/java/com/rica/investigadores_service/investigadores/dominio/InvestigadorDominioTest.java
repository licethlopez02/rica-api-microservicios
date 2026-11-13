package com.rica.investigadores_service.investigadores.dominio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InvestigadorDominioTest {

    @Test
    void correoInstitucionalAceptaCorreosDeLaUniversidad() {
        CorreoInstitucional correo = new CorreoInstitucional("ana.torres@uptc.edu.co");

        assertEquals("ana.torres@uptc.edu.co", correo.valor());
    }

    @Test
    void correoInstitucionalRechazaCorreosDeOtrosDominios() {
        assertThrows(IllegalArgumentException.class,
                () -> new CorreoInstitucional("ana@example.com"));
    }

    @Test
    void investigadorPuedeIniciarEliminacionUnaVezCreado() {
        Investigador investigador = new Investigador(
                null,
                "Ana Torres",
                new CorreoInstitucional("ana.torres@uptc.edu.co"),
                "GIT-UPTC");

        assertEquals(EstadoInvestigador.ACTIVO, investigador.getEstado());

        investigador.marcarEnEliminacion();

        assertTrue(investigador.estaEnEliminacion());
        assertEquals(EstadoInvestigador.EN_ELIMINACION, investigador.getEstado());
    }
}
