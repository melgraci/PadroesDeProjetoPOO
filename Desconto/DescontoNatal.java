package Desconto;

public class DescontoNatal implements Desconto {

    @Override
    public double aplicarDesconto(double valor) {
        return valor * 0.80; 
    }
}