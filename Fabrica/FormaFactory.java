package Fabrica;

public class FormaFactory {

    public static FormaGeometrica criarForma(String tipo) {

        if(tipo.equalsIgnoreCase("circulo")) {
            return new Circulo();
        }

        if(tipo.equalsIgnoreCase("quadrado")) {
            return new Quadrado();
        }

        if(tipo.equalsIgnoreCase("triangulo")) {
            return new Triangulo();
        }

        return null;
    }
}