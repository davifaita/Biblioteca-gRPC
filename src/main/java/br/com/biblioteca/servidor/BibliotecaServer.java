package br.com.biblioteca.servidor;

import br.com.biblioteca.grpc.*; // Importa todas as classes geradas pelo gRPC
import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.stub.StreamObserver;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class BibliotecaServer {

    private final Server server;

    public BibliotecaServer(int port) {
        server = ServerBuilder.forPort(port)
                .addService(new BibliotecaServiceImpl())
                .build();
    }

    public void start() throws IOException {
        server.start();
        System.out.println("Servidor gRPC iniciado na porta " + server.getPort());
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.err.println("*** Desligando o servidor gRPC pois a JVM está sendo finalizada ***");
            BibliotecaServer.this.stop();
            System.err.println("*** Servidor desligado ***");
        }));
    }

    public void stop() {
        if (server != null) {
            server.shutdown();
        }
    }

    private void blockUntilShutdown() throws InterruptedException {
        if (server != null) {
            server.awaitTermination();
        }
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        BibliotecaServer server = new BibliotecaServer(50051);
        server.start();
        server.blockUntilShutdown();
    }

    // --- Implementação da Lógica do Serviço ---
    static class BibliotecaServiceImpl extends BibliotecaGrpc.BibliotecaImplBase {

        // Usamos ConcurrentHashMap para segurança em ambiente com múltiplas threads.
        private final Map<String, Livro> acervo = new ConcurrentHashMap<>();

        public BibliotecaServiceImpl() {
            // Populando o acervo inicial
            acervo.put("O Senhor dos Anéis", new Livro("O Senhor dos Anéis"));
            acervo.put("1984", new Livro("1984"));
            acervo.put("Dom Quixote", new Livro("Dom Quixote"));
        }

        @Override
        public void listarLivrosDisponiveis(ConsultaLivrosRequest request, StreamObserver<ListaLivrosResponse> responseObserver) {
            System.out.println("LOG: Listando livros disponíveis.");
            ListaLivrosResponse.Builder responseBuilder = ListaLivrosResponse.newBuilder();

            acervo.values().stream()
                    .filter(livro -> livro.disponivel)
                    .forEach(livro -> responseBuilder.addTitulos(livro.titulo));

            responseObserver.onNext(responseBuilder.build());
            responseObserver.onCompleted();
        }

        @Override
        public void reservarLivro(OperacaoLivroRequest request, StreamObserver<StatusResponse> responseObserver) {
            System.out.println("LOG: Tentando reservar '" + request.getTitulo() + "' para " + request.getUsuario());
            StatusResponse.Builder responseBuilder = StatusResponse.newBuilder();

            Livro livro = acervo.get(request.getTitulo());
            if (livro != null && livro.disponivel) {
                livro.disponivel = false;
                livro.usuarioEmprestado = request.getUsuario();
                responseBuilder.setSucesso(true);
            } else {
                responseBuilder.setSucesso(false).setMensagemErro("Livro não encontrado ou indisponível.");
            }

            responseObserver.onNext(responseBuilder.build());
            responseObserver.onCompleted();
        }

        // Implementação dos outros métodos...
        @Override
        public void devolverLivro(OperacaoLivroRequest request, StreamObserver<StatusResponse> responseObserver) {
            System.out.println("LOG: Tentando devolver '" + request.getTitulo() + "' de " + request.getUsuario());
            StatusResponse.Builder responseBuilder = StatusResponse.newBuilder();
            Livro livro = acervo.get(request.getTitulo());

            if (livro != null && !livro.disponivel && request.getUsuario().equals(livro.usuarioEmprestado)) {
                livro.disponivel = true;
                livro.usuarioEmprestado = "";
                responseBuilder.setSucesso(true);
            } else {
                responseBuilder.setSucesso(false).setMensagemErro("Livro não encontrado ou não estava com este usuário.");
            }
            responseObserver.onNext(responseBuilder.build());
            responseObserver.onCompleted();
        }

        @Override
        public void listarLivrosUsuario(ConsultaUsuarioRequest request, StreamObserver<ListaLivrosResponse> responseObserver) {
             System.out.println("LOG: Listando livros de " + request.getUsuario());
             ListaLivrosResponse.Builder responseBuilder = ListaLivrosResponse.newBuilder();

             acervo.values().stream()
                .filter(livro -> !livro.disponivel && request.getUsuario().equals(livro.usuarioEmprestado))
                .forEach(livro -> responseBuilder.addTitulos(livro.titulo));

             responseObserver.onNext(responseBuilder.build());
             responseObserver.onCompleted();
        }
    }
}

// Classe auxiliar para representar um livro no servidor
class Livro {
    String titulo;
    boolean disponivel = true;
    String usuarioEmprestado = "";

    public Livro(String titulo) {
        this.titulo = titulo;
    }
}