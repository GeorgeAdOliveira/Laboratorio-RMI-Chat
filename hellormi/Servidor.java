import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;

public class Servidor extends UnicastRemoteObject implements ServidorRemoto {

    protected Servidor() throws RemoteException {
        super();
    }

    public void escreveMsg(String msg) throws RemoteException {
        System.out.println("Mensagem recebida: " + msg);
    }

    public Date dataDeHoje() throws RemoteException {
        return new Date();
    }

    public static void main(String[] args) {
        try {
            // Cria o RMI Registry via código (dispensa rmiregistry)
            LocateRegistry.createRegistry(1099);

            Servidor servidor = new Servidor();
            Naming.rebind("Servidor", servidor);

            System.out.println("Servidor RMI rodando (Java 17)...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
