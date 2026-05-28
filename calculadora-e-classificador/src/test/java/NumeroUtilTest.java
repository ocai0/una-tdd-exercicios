import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class NumeroUtilTest {

    @Test
    void deveRetornarTrueParaNumeroPar() {
        NumeroUtil util = new NumeroUtil();
        assertTrue(util.ehPar(4));
    }

    @Test
    void deveRetornarFalseParaNumeroImpar() {
        NumeroUtil util = new NumeroUtil();
        assertFalse(util.ehPar(5));
    }
}