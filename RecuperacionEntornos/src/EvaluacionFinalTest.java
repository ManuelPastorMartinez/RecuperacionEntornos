import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EvaluacionFinalTest {



    @Test
    public void calcularNotaFinal() {

        EvaluacionFinal evaluacion  = new EvaluacionFinal();
        double resultado = evaluacion.calcularNotaFinal(6,7,8);

        assertEquals(6.699999999999999, resultado);
    }

    @Test
    public void obtenerResultadoSuspenso() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertEquals("Suspenso", evaluacion.obtenerResultado(4.9));
    }

    @Test
    public void obtenerResultadoAprobado() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertEquals("Aprobado", evaluacion.obtenerResultado(5.0));
    }

    @Test
    public void obtenerResultadoNotable() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertEquals("Notable", evaluacion.obtenerResultado(7.0));
    }

    @Test
    public void obtenerResultadoSobresaliente() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertEquals("Sobresaliente", evaluacion.obtenerResultado(9.0));
    }

    @Test
    public void obtenerResultadoCasoLimite1() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertEquals("Suspenso", evaluacion.obtenerResultado(4.9));
    }

    @Test
    public void obtenerResultadoCasoLimite2() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertEquals("Aprobado", evaluacion.obtenerResultado(5.0));
    }

    @Test
    public void obtenerResultadoCasoLimite3() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertEquals("Notable", evaluacion.obtenerResultado(6.9));
    }

    @Test
    public void obtenerResultadoCasoLimite4() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertEquals("Notable", evaluacion.obtenerResultado(7.0));
    }

    @Test
    public void obtenerResultadoCasoLimite5() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertEquals("Notable", evaluacion.obtenerResultado(8.9));
    }

    @Test
    public void obtenerResultadoCasoLimite6() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertEquals("Sobresaliente", evaluacion.obtenerResultado(9.0));
    }

    @Test
    public void obtenerResultadoCasoExcepcion1() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertThrows(IllegalArgumentException.class, () -> evaluacion.obtenerResultado(-1));
    }

    @Test
    public void obtenerResultadoCasoExcepcion2() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertThrows(IllegalArgumentException.class, () -> evaluacion.obtenerResultado(11));
    }


    @Test
    public void estaAprobadoCaso1() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertTrue(evaluacion.estaAprobado(5.0));
    }

    @Test
    public void estaAprobadoCaso2() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertFalse(evaluacion.estaAprobado(4.0));
    }

    @Test
    public void estaAprobadoCasoExcepcion1() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertThrows(IllegalArgumentException.class, () -> evaluacion.estaAprobado(-1));

    }

    @Test
    public void estaAprobadoCasoExcepcion2() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        assertThrows(IllegalArgumentException.class, () -> evaluacion.estaAprobado(11));
    }

    @Test
    public void calcularMedia() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        double notas[] = {4.0,6.0,5.0};
        assertEquals(5.0,evaluacion.calcularMedia(notas));
    }

    @Test
    public void calcularMediaExcepcion1() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        double notas[] = {};
        assertThrows(IllegalArgumentException.class,() -> evaluacion.calcularMedia(notas));
    }

    @Test
    public void calcularMediaExcepcion2() {
        EvaluacionFinal evaluacion = new EvaluacionFinal();
        double notas[] = null;
        assertThrows(IllegalArgumentException.class,() -> evaluacion.calcularMedia(notas));
    }
}