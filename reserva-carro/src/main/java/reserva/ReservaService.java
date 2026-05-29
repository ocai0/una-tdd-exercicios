package main.java.reserva;

import java.util.Set;

public class ReservaService {
    private Set<String> cidadesSuportadas = Set.of("BELO HORIZONTE", "CONTAGEM");
    public String reservar(String cidade, String endereco) {
        if(this.cidadesSuportadas.contains(cidade.toUpperCase())) return "Motorista a caminho";
        return "Área fora da cobertura";
    }
}