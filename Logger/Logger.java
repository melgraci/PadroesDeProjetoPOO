import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Logger {

    private static Logger instancia;

    private Logger() {
    }

    public static Logger getInstance() {
        if (instancia == null) {
            instancia = new Logger();
        }
        return instancia;
    }

    public void registrar(String mensagem) {
        try {
            PrintWriter writer = new PrintWriter(
                    new FileWriter("log.txt", true));

            writer.println(mensagem);
            writer.close();

        } catch (IOException e) {
            System.out.println("Erro ao gravar log.");
        }
    }
}