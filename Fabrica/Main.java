package Fabrica;

public class Main {

    public static void main(String[] args) {

        FormaGeometrica forma = FormaFactory.criarForma("circulo");

        forma.desenhar();
    }
}

