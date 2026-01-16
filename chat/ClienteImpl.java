package chat;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class ClienteImpl extends UnicastRemoteObject
        implements ClienteRemoto {

    private String apelido;

    protected ClienteImpl(String apelido)
            throws RemoteException {
        super();
        this.apelido = apelido;
    }

    public void receberMensagem(String de, String msg)
            throws RemoteException {
        System.out.println("[" + de + "]: " + msg);
    }
}
