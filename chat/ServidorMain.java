package chat;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;
import java.util.*;

public class ServidorMain extends UnicastRemoteObject
        implements ServidorRemoto {

    private Map<String, ClienteRemoto> clientes = new HashMap<>();

    protected ServidorMain() throws RemoteException {
        super();
    }

    public synchronized boolean registrarCliente(String apelido,
                                                  ClienteRemoto cliente)
            throws RemoteException {

        if (clientes.containsKey(apelido)) {
            return false;
        }
        clientes.put(apelido, cliente);
        System.out.println("Cliente conectado: @" + apelido);
        return true;
    }

    public synchronized List<String> listarClientes()
            throws RemoteException {
        return new ArrayList<>(clientes.keySet());
    }

    public synchronized ClienteRemoto buscarCliente(String apelido)
            throws RemoteException {
        return clientes.get(apelido);
    }

    public synchronized void enviarMensagemSala(String de, String msg)
            throws RemoteException {

        for (ClienteRemoto c : clientes.values()) {
            c.receberMensagem(de, msg);
        }
    }

    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            ServidorMain servidor = new ServidorMain();
            Naming.rebind("ChatServidor", servidor);
            System.out.println("Servidor de chat RMI ativo...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}