package br.com.biblioteca.cliente;

import br.com.biblioteca.grpc.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class BibliotecaClient {
    private final ManagedChannel channel;
    private final BibliotecaGrpc.BibliotecaBlockingStub blockingStub;

    public BibliotecaClient(String host, int port) {
        channel = ManagedChannelBuilder.forAddress(host, port)
                .usePlaintext() // Apenas para desenvolvimento. Em produção, use TLS.
                .build();
        blockingStub = BibliotecaGrpc.newBlockingStub(channel);
    }

    public void shutdown() throws InterruptedException {
        channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
    }

    public void listarLivrosDisponiveis() {
        System.out.println("\n--- Livros Disponíveis ---");
        ConsultaLivrosRequest request = ConsultaLivrosRequest.newBuilder().build();
        ListaLivrosResponse response = blockingStub.listarLivrosDisponiveis(request);
        if (response.getTitulosCount() == 0) {
            System.out.println("Nenhum livro disponível.");
        } else {
            response.getTitulosList().forEach(System.out::println);
        }
    }

    public void reservarLivro(String titulo, String usuario) {
        OperacaoLivroRequest request = OperacaoLivroRequest.newBuilder()
                .setTitulo(titulo)
                .setUsuario(usuario)
                .build();
        StatusResponse response = blockingStub.reservarLivro(request);
        if (response.getSucesso()) {
            System.out.println("Livro reservado com sucesso!");
        } else {
            System.out.println("Falha ao reservar: " + response.getMensagemErro());
        }
    }
    
    // Implementar outros métodos...
    public void devolverLivro(String titulo, String usuario) {
         OperacaoLivroRequest request = OperacaoLivroRequest.newBuilder()
                .setTitulo(titulo)
                .setUsuario(usuario)
                .build();
        StatusResponse response = blockingStub.devolverLivro(request);
        if (response.getSucesso()) {
            System.out.println("Livro devolvido com sucesso!");
        } else {
            System.out.println("Falha ao devolver: " + response.getMensagemErro());
        }
    }

    public void listarLivrosDoUsuario(String usuario) {
        System.out.println("\n--- Seus Livros Emprestados ---");
        ConsultaUsuarioRequest request = ConsultaUsuarioRequest.newBuilder().setUsuario(usuario).build();
        ListaLivrosResponse response = blockingStub.listarLivrosUsuario(request);
         if (response.getTitulosCount() == 0) {
            System.out.println("Você não possui livros emprestados.");
        } else {
            response.getTitulosList().forEach(System.out::println);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        BibliotecaClient client = new BibliotecaClient("localhost", 50051);
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome de usuário: ");
        String usuario = scanner.nextLine();

        int escolha = 0;
        while (escolha != 5) {
            System.out.println("\n---------- MENU DA BIBLIOTECA ----------");
            System.out.println("1. Listar livros disponíveis");
            System.out.println("2. Reservar um livro");
            System.out.println("3. Devolver um livro");
            System.out.println("4. Listar meus empréstimos");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            
            try {
                escolha = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e){
                escolha = 0;
            }

            String titulo;
            switch (escolha) {
                case 1:
                    client.listarLivrosDisponiveis();
                    break;
                case 2:
                    System.out.print("Digite o título para reservar: ");
                    titulo = scanner.nextLine();
                    client.reservarLivro(titulo, usuario);
                    break;
                case 3:
                     System.out.print("Digite o título para devolver: ");
                    titulo = scanner.nextLine();
                    client.devolverLivro(titulo, usuario);
                    break;
                case 4:
                    client.listarLivrosDoUsuario(usuario);
                    break;
                case 5:
                    System.out.println("Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }

        client.shutdown();
        scanner.close();
    }
}