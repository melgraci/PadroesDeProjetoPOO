package Desconto;

public class Main {
    public static void main(String[] args) {

        CarrinhoCompras carrinho = new CarrinhoCompras(100);

        carrinho.setDesconto(new DescontoNatal());
        System.out.println(carrinho.calcularTotal());

        carrinho.setDesconto(new DescontoBlackFriday());
        System.out.println(carrinho.calcularTotal());

        carrinho.setDesconto(new SemDesconto());
        System.out.println(carrinho.calcularTotal());
    }
} 