package Desconto;

public class CarrinhoCompras {

    private double valorTotal;
    private Desconto desconto;

    public CarrinhoCompras(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public void setDesconto(Desconto desconto) {
        this.desconto = desconto;
    }

    public double calcularTotal() {
        return desconto.aplicarDesconto(valorTotal);
    }
}