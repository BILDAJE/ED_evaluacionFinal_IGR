package controladores;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GestorBibliotecaTest {

    GestorBiblioteca biblioteca;

    @BeforeEach
    void preparacion() {
        biblioteca = new GestorBiblioteca(10);
    }

    @Test
    void testPrestarLibro() {

        // comprobamos que se puede prestar un libro
        assertTrue(biblioteca.prestarLibro());

        // comprobamos que el stock baja en 1
        assertEquals(9, biblioteca.getStock());
    }

    @Test
    void testPrestarLibroSinStock() {

        GestorBiblioteca bibliotecaVacia = new GestorBiblioteca(0);

        // comprobamos que no se puede prestar si no hay stock
        assertFalse(bibliotecaVacia.prestarLibro());

        // comprobamos que el stock no cambia
        assertEquals(0, bibliotecaVacia.getStock());
    }

    @Test
    void testDevolverLibroSinRetraso() {

        // comprobamos que sin retraso la multa es 0
        assertEquals(0.0, biblioteca.devolverLibro(0, false), 0.01);

        // comprobamos que el stock aumenta en 1
        assertEquals(11, biblioteca.getStock());
    }

     @Test
    void testDevolverLibroConRetraso() {

        // comprobamos la multa de 5 días de retraso
        assertEquals(2.5, biblioteca.devolverLibro(5, false), 0.01);
    }

     @Test
    void testDevolverLibroLimitePenalizacion() {

        // comprobamos que con 10 días exactos no hay penalización extra
        assertEquals(5.0, biblioteca.devolverLibro(10, false), 0.01);
    }

    @Test
    void testDevolverLibroConPenalizacion() {

        // comprobamos que con más de 10 días sí hay penalización extra
        assertEquals(10.5, biblioteca.devolverLibro(11, false), 0.01);
    }

    @Test
    void testDevolverLibroConDescuentoSocio() {

        // comprobamos el descuento del 10% para socios
        assertEquals(2.25, biblioteca.devolverLibro(5, true), 0.01);
    }

    @Test
    void testDevolverLibroConPenalizacionYSocio() {

        // comprobamos penalización más descuento de socio
        assertEquals(9.45, biblioteca.devolverLibro(11, true), 0.01);
    }

    @Test
    void testDevolverLoteNulo() {

        // comprobamos que si el array es nulo la multa total es 0
        assertEquals(0.0, biblioteca.devolverLote(null, false), 0.01);
    }

    @Test
    void testDevolverLoteVacio() {

        // comprobamos que si el array está vacío la multa total es 0
        assertEquals(0.0, biblioteca.devolverLote(new int[] {}, false), 0.01);
    }

     @Test
    void testDevolverLoteNormal() {

        // comprobamos que suma las multas de todos los libros del lote
        assertEquals(3.0, biblioteca.devolverLote(new int[] { 1, 2, 3 }, false), 0.01);
    }

    @Test
    void testDevolverLoteSocio() {

        // comprobamos que aplica descuento de socio a cada libro del lote
        assertEquals(2.7, biblioteca.devolverLote(new int[] { 1, 2, 3 }, true), 0.01);
    }

    @Test
    void testDevolverLoteBonificacionMasiva() {

        // comprobamos que con 5 libros o más se restan 2 euros
        assertEquals(5.5, biblioteca.devolverLote(new int[] { 1, 2, 3, 4, 5 }, false), 0.01);
    }

    @Test
    void testDevolverLoteBonificacionMasivaSocio() {

        // comprobamos bonificación masiva junto con descuento de socio
        assertEquals(4.75, biblioteca.devolverLote(new int[] { 1, 2, 3, 4, 5 }, true), 0.01);
    }
}