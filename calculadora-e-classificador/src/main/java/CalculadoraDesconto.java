public class CalculadoraDesconto {
    public double calcularValorFinal(double valorCompra) {
        if(valorCompra < 0) throw new IllegalArgumentException("Valor não pode ser negativo");
        if(valorCompra > 500) return valorCompra - valorCompra * .1;
        if(valorCompra > 100 && valorCompra < 499.99) return valorCompra - valorCompra * .05;
        return valorCompra;
    }
}