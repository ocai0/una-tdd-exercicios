package reserva.steps;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import main.java.reserva.ReservaService;
import io.cucumber.java.pt.Então;
import static org.junit.jupiter.api.Assertions.*;

public class ReservaSteps {
    ReservaService service;
    String result;
    @Dado("que o sistema de reserva foi inicializado")
    public void que_o_sistema_de_reserva_foi_inicializado() {
        service = new ReservaService();
    }

    @Quando("o usuário solicitar uma reserva para a cidade de {string} e o endereço {string}")
    public void o_usuário_solicitar_uma_reserva_para_a_cidade_de_e_o_endereço(String cidade, String endereco) {
        result = service.reservar(cidade, endereco);
    }

    @Então("a reserva deve ser realizada com sucesso e a mensagem retornada deve ser {string}")
    public void a_reserva_não_deve_ser_realizada(String msgEsperada) {
        assertEquals(result, msgEsperada);
    }
    
    @Então("a reserva não deve ser realizada e a mensagem retornada deve ser {string}")
    public void a_reserva_não_deve_ser_realizada_e_a_mensagem_retornada_deve_ser(String msgEsperada) {
        assertEquals(result, msgEsperada);
    }

}