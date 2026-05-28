import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculadoraDescontoTest {

    @Test
    void deveRetornarOValorQuandoMenorQue100() {
        CalculadoraDesconto calc = new CalculadoraDesconto();
        assertEquals(calc.calcularValorFinal(99), 99);
    }

    @Test
    void deveRetornarOValorCom5DescontoQuandoEntre100E499() {
        CalculadoraDesconto calc = new CalculadoraDesconto();
        assertEquals(calc.calcularValorFinal(200), 190);
    }

    @Test
    void deveRetornarOValorCom10DescontoQuandoAcima500() {
        CalculadoraDesconto calc = new CalculadoraDesconto();
        assertEquals(calc.calcularValorFinal(600), 540);
    }

    @Test
    void deveSoltarExceptionQuandoValorNegativo() {
        CalculadoraDesconto calc = new CalculadoraDesconto();
        assertThrows(IllegalArgumentException.class, () -> {
            calc.calcularValorFinal(-1);
        });
    }
}