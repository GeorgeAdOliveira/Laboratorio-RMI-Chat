package chat;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface ServidorRemoto extends Remote {

    boolean registrarCliente(String apelido, ClienteRemoto cliente)
            throws RemoteException;

    List<String> listarClientes() throws RemoteException;

    ClienteRemoto buscarCliente(String apelido)
            throws RemoteException;

    void enviarMensagemSala(String de, String msg)
            throws RemoteException;
}
