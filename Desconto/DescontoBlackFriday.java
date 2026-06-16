package Desconto;

public class DescontoBlackFriday implements Desconto {

    @Override
    public double aplicarDesconto(double valor) {
        return valor * 0.70; // 30% de desconto
    }
}
