public class ClassificadorAluno {
    public String classificar(double notaFinal, double frequencia) {
        if(notaFinal < 0) throw new IllegalArgumentException("Nota não pode ser menor que 0");
        if(notaFinal > 10) throw new IllegalArgumentException("Nota não pode ser maior que 10");
        if(frequencia < 0) throw new IllegalArgumentException("Frequência não pode ser menor que 0");
        if(frequencia > 100) throw new IllegalArgumentException("Frequência não pode ser maior que 100");
        if(frequencia < 75) return "Reprovado por frequência";
        if(notaFinal < 5) return "Reprovado por nota";
        if(notaFinal < 7) return "Recuperação";
        return "Aprovado";
    }
}