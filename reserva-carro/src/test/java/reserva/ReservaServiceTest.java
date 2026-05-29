package reserva;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ReservaServiceTest {
    private ReservaService item = new ReservaService();
    @Test
    void deveRetornarAreaForaDaCobertura() {
        assertEquals(item.reservar("Belo Horizonte", "Rua do testador 1"), "Motorista a caminho");
        assertEquals(item.reservar("Contagem", "Rua do testador 2"), "Motorista a caminho");
    }
    
    @Test
    void deveRetornarMotoristaACaminho() {
        assertEquals(item.reservar("Juíz de Fora", "Rua do testador 4"), "Área fora da cobertura");
        assertEquals(item.reservar("Uberlândia", "Rua do testador 6"), "Área fora da cobertura");
    }

}