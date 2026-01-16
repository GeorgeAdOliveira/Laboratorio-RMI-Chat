import java.rmi.Naming;
import java.util.Date;

public class Cliente {

    public static void main(String[] args) throws Exception {

        String host = "127.0.0.1";
        if (args.length == 1) host = args[0];

        String nomeRemoto = "//" + host + "/Servidor";
        ServidorRemoto servidor =
                (ServidorRemoto) Naming.lookup(nomeRemoto);

        servidor.escreveMsg("Hello, fellows!!!!");

        Date data = servidor.dataDeHoje();
        System.out.println("Data/hora do servidor: " + data);
    }
}
