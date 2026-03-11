package controladores;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GestorSuscripcionesTest {

    GestorSuscripciones gestor;

    @BeforeEach
    void preparacion() {
        gestor = new GestorSuscripciones();
    }

    @Test
    void testCostoBasico() {

        // comprobamos costo mensual del plan básico
        assertEquals(30.0, gestor.calcularCosto("basico", 3, false), 0.01);
    }

  @Test
    void testCostoPremium() {

        // comprobamos costo mensual del plan premium
        assertEquals(45.0, gestor.calcularCosto("premium", 3, false), 0.01);
    }

    @Test
    void testDescuentoAnual() {

        // comprobamos descuento del 10% al contratar 12 meses
        assertEquals(108.0, gestor.calcularCosto("basico", 12, false), 0.01);
    }

    @Test
    void testCodigoPromo() {

        // comprobamos que se restan 20 euros con código promocional
        assertEquals(10.0, gestor.calcularCosto("basico", 3, true), 0.01);
    }

    @Test
    void testCostoMinimo() {

        // comprobamos que el costo nunca sea negativo
        assertEquals(0.0, gestor.calcularCosto("basico", 1, true), 0.01);
    }

    @Test
    void testEstrenoPremium() {

        // comprobamos que premium siempre puede ver estrenos
        assertTrue(gestor.puedeVerEstreno("premium", 1));
    }

    @Test
    void testEstrenoBasicoSinTiempo() {

        // comprobamos que básico con menos de 30 días no puede ver estreno
        assertFalse(gestor.puedeVerEstreno("basico", 10));
    }

    @Test
    void testEstrenoBasicoConTiempo() {

        // comprobamos que básico con 30 días o más sí puede ver estreno
        assertTrue(gestor.puedeVerEstreno("basico", 30));
    }

    @Test
    void testUpgradePlan() {

        // comprobamos que se permite pasar de básico a premium
        assertTrue(gestor.cambiarPlan("basico", "premium", 0));
    }

   @Test
    void testDowngradePlan() {

        // comprobamos que no se permite pasar de premium a básico
        assertFalse(gestor.cambiarPlan("premium", "basico", 0));
    }

    @Test
    void testCambioConDeuda() {

        // comprobamos que con deuda no se puede cambiar de plan
        assertFalse(gestor.cambiarPlan("basico", "premium", 10));
    }

    @Test
    void testCambioMismoPlan() {

        // comprobamos que cambiar al mismo plan no realiza cambio
        assertFalse(gestor.cambiarPlan("premium", "premium", 0));
    }
}