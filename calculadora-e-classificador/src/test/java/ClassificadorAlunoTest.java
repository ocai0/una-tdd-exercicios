import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ClassificadorAlunoTest {
    ClassificadorAluno cl = new ClassificadorAluno();
    @Test
    void deveAprovarAluno() {
        double nota = 8;
        double frequencia = 90;
        assertEquals(cl.classificar(nota, frequencia), "Aprovado");
    }
    @Test
    void deveRecuperarAluno() {
        double nota = 6;
        double frequencia = 75;
        assertEquals(cl.classificar(nota, frequencia), "Recuperação");
    }
    @Test
    void deveReprovarAlunoPorNota() {
        double nota = 4;
        double frequencia = 80;
        assertEquals(cl.classificar(nota, frequencia), "Reprovado por nota");
    }
    @Test
    void deveReprovarAlunoPorFrequencia() {
        double nota = 10;
        double frequencia = 60;
        assertEquals(cl.classificar(nota, frequencia), "Reprovado por frequência");
    }
    @Test
    void deveSoltarUmaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> {
            cl.classificar(-1, 2);
        });
    }

}