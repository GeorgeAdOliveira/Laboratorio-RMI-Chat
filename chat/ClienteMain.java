package chat;

import java.rmi.Naming;
import java.util.Scanner;

public class ClienteMain {

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Digite seu @: ");
            String apelido = sc.nextLine();

            ServidorRemoto servidor =
                    (ServidorRemoto) Naming.lookup("//localhost/ChatServidor");

            ClienteRemoto cliente =
                    new ClienteImpl(apelido);

            if (!servidor.registrarCliente(apelido, cliente)) {
                System.out.println("Esse @ já está em uso.");
                return;
            }

            while (true) {
                System.out.println("\n1 - Sala");
                System.out.println("2 - Mensagem privada");
                System.out.println("3 - Listar clientes");
                System.out.print("Opção: ");

                int op = Integer.parseInt(sc.nextLine());

                if (op == 1) {
                    System.out.print("Mensagem: ");
                    servidor.enviarMensagemSala(apelido, sc.nextLine());
                }

                if (op == 2) {
                    System.out.print("@ do destino: ");
                    String dest = sc.nextLine();
                    ClienteRemoto outro =
                            servidor.buscarCliente(dest);

                    if (outro != null) {
                        System.out.print("Mensagem: ");
                        outro.receberMensagem(apelido, sc.nextLine());
                    } else {
                        System.out.println("Cliente não encontrado.");
                    }
                }

                if (op == 3) {
                    System.out.println("Clientes ativos:");
                    servidor.listarClientes()
                            .forEach(c -> System.out.println("@" + c));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

