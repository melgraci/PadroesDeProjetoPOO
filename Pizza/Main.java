package Pizza;

public class Main {
    public static void main(String[] args) {

        Pizza pizza1 = new Pizza.Builder("Média")
                .build();

        Pizza pizza2 = new Pizza.Builder("Grande")
                .queijoExtra()
                .bordaRecheada()
                .build();

        Pizza pizza3 = new Pizza.Builder("Família")
                .queijoExtra()
                .bordaRecheada()
                .molhoEspecial()
                .build();

        System.out.println(pizza1);
        System.out.println(pizza2);
        System.out.println(pizza3);
    }
}