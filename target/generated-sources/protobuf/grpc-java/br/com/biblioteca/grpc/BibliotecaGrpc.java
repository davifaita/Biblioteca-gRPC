package br.com.biblioteca.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.64.0)",
    comments = "Source: biblioteca.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class BibliotecaGrpc {

  private BibliotecaGrpc() {}

  public static final java.lang.String SERVICE_NAME = "biblioteca.Biblioteca";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<br.com.biblioteca.grpc.ConsultaLivrosRequest,
      br.com.biblioteca.grpc.ListaLivrosResponse> getListarLivrosDisponiveisMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListarLivrosDisponiveis",
      requestType = br.com.biblioteca.grpc.ConsultaLivrosRequest.class,
      responseType = br.com.biblioteca.grpc.ListaLivrosResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.com.biblioteca.grpc.ConsultaLivrosRequest,
      br.com.biblioteca.grpc.ListaLivrosResponse> getListarLivrosDisponiveisMethod() {
    io.grpc.MethodDescriptor<br.com.biblioteca.grpc.ConsultaLivrosRequest, br.com.biblioteca.grpc.ListaLivrosResponse> getListarLivrosDisponiveisMethod;
    if ((getListarLivrosDisponiveisMethod = BibliotecaGrpc.getListarLivrosDisponiveisMethod) == null) {
      synchronized (BibliotecaGrpc.class) {
        if ((getListarLivrosDisponiveisMethod = BibliotecaGrpc.getListarLivrosDisponiveisMethod) == null) {
          BibliotecaGrpc.getListarLivrosDisponiveisMethod = getListarLivrosDisponiveisMethod =
              io.grpc.MethodDescriptor.<br.com.biblioteca.grpc.ConsultaLivrosRequest, br.com.biblioteca.grpc.ListaLivrosResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListarLivrosDisponiveis"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.com.biblioteca.grpc.ConsultaLivrosRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.com.biblioteca.grpc.ListaLivrosResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BibliotecaMethodDescriptorSupplier("ListarLivrosDisponiveis"))
              .build();
        }
      }
    }
    return getListarLivrosDisponiveisMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.com.biblioteca.grpc.OperacaoLivroRequest,
      br.com.biblioteca.grpc.StatusResponse> getReservarLivroMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReservarLivro",
      requestType = br.com.biblioteca.grpc.OperacaoLivroRequest.class,
      responseType = br.com.biblioteca.grpc.StatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.com.biblioteca.grpc.OperacaoLivroRequest,
      br.com.biblioteca.grpc.StatusResponse> getReservarLivroMethod() {
    io.grpc.MethodDescriptor<br.com.biblioteca.grpc.OperacaoLivroRequest, br.com.biblioteca.grpc.StatusResponse> getReservarLivroMethod;
    if ((getReservarLivroMethod = BibliotecaGrpc.getReservarLivroMethod) == null) {
      synchronized (BibliotecaGrpc.class) {
        if ((getReservarLivroMethod = BibliotecaGrpc.getReservarLivroMethod) == null) {
          BibliotecaGrpc.getReservarLivroMethod = getReservarLivroMethod =
              io.grpc.MethodDescriptor.<br.com.biblioteca.grpc.OperacaoLivroRequest, br.com.biblioteca.grpc.StatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReservarLivro"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.com.biblioteca.grpc.OperacaoLivroRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.com.biblioteca.grpc.StatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BibliotecaMethodDescriptorSupplier("ReservarLivro"))
              .build();
        }
      }
    }
    return getReservarLivroMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.com.biblioteca.grpc.OperacaoLivroRequest,
      br.com.biblioteca.grpc.StatusResponse> getDevolverLivroMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DevolverLivro",
      requestType = br.com.biblioteca.grpc.OperacaoLivroRequest.class,
      responseType = br.com.biblioteca.grpc.StatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.com.biblioteca.grpc.OperacaoLivroRequest,
      br.com.biblioteca.grpc.StatusResponse> getDevolverLivroMethod() {
    io.grpc.MethodDescriptor<br.com.biblioteca.grpc.OperacaoLivroRequest, br.com.biblioteca.grpc.StatusResponse> getDevolverLivroMethod;
    if ((getDevolverLivroMethod = BibliotecaGrpc.getDevolverLivroMethod) == null) {
      synchronized (BibliotecaGrpc.class) {
        if ((getDevolverLivroMethod = BibliotecaGrpc.getDevolverLivroMethod) == null) {
          BibliotecaGrpc.getDevolverLivroMethod = getDevolverLivroMethod =
              io.grpc.MethodDescriptor.<br.com.biblioteca.grpc.OperacaoLivroRequest, br.com.biblioteca.grpc.StatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DevolverLivro"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.com.biblioteca.grpc.OperacaoLivroRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.com.biblioteca.grpc.StatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BibliotecaMethodDescriptorSupplier("DevolverLivro"))
              .build();
        }
      }
    }
    return getDevolverLivroMethod;
  }

  private static volatile io.grpc.MethodDescriptor<br.com.biblioteca.grpc.ConsultaUsuarioRequest,
      br.com.biblioteca.grpc.ListaLivrosResponse> getListarLivrosUsuarioMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListarLivrosUsuario",
      requestType = br.com.biblioteca.grpc.ConsultaUsuarioRequest.class,
      responseType = br.com.biblioteca.grpc.ListaLivrosResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<br.com.biblioteca.grpc.ConsultaUsuarioRequest,
      br.com.biblioteca.grpc.ListaLivrosResponse> getListarLivrosUsuarioMethod() {
    io.grpc.MethodDescriptor<br.com.biblioteca.grpc.ConsultaUsuarioRequest, br.com.biblioteca.grpc.ListaLivrosResponse> getListarLivrosUsuarioMethod;
    if ((getListarLivrosUsuarioMethod = BibliotecaGrpc.getListarLivrosUsuarioMethod) == null) {
      synchronized (BibliotecaGrpc.class) {
        if ((getListarLivrosUsuarioMethod = BibliotecaGrpc.getListarLivrosUsuarioMethod) == null) {
          BibliotecaGrpc.getListarLivrosUsuarioMethod = getListarLivrosUsuarioMethod =
              io.grpc.MethodDescriptor.<br.com.biblioteca.grpc.ConsultaUsuarioRequest, br.com.biblioteca.grpc.ListaLivrosResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListarLivrosUsuario"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.com.biblioteca.grpc.ConsultaUsuarioRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  br.com.biblioteca.grpc.ListaLivrosResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BibliotecaMethodDescriptorSupplier("ListarLivrosUsuario"))
              .build();
        }
      }
    }
    return getListarLivrosUsuarioMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BibliotecaStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BibliotecaStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BibliotecaStub>() {
        @java.lang.Override
        public BibliotecaStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BibliotecaStub(channel, callOptions);
        }
      };
    return BibliotecaStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BibliotecaBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BibliotecaBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BibliotecaBlockingStub>() {
        @java.lang.Override
        public BibliotecaBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BibliotecaBlockingStub(channel, callOptions);
        }
      };
    return BibliotecaBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BibliotecaFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BibliotecaFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BibliotecaFutureStub>() {
        @java.lang.Override
        public BibliotecaFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BibliotecaFutureStub(channel, callOptions);
        }
      };
    return BibliotecaFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void listarLivrosDisponiveis(br.com.biblioteca.grpc.ConsultaLivrosRequest request,
        io.grpc.stub.StreamObserver<br.com.biblioteca.grpc.ListaLivrosResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListarLivrosDisponiveisMethod(), responseObserver);
    }

    /**
     */
    default void reservarLivro(br.com.biblioteca.grpc.OperacaoLivroRequest request,
        io.grpc.stub.StreamObserver<br.com.biblioteca.grpc.StatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReservarLivroMethod(), responseObserver);
    }

    /**
     */
    default void devolverLivro(br.com.biblioteca.grpc.OperacaoLivroRequest request,
        io.grpc.stub.StreamObserver<br.com.biblioteca.grpc.StatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDevolverLivroMethod(), responseObserver);
    }

    /**
     */
    default void listarLivrosUsuario(br.com.biblioteca.grpc.ConsultaUsuarioRequest request,
        io.grpc.stub.StreamObserver<br.com.biblioteca.grpc.ListaLivrosResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListarLivrosUsuarioMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service Biblioteca.
   */
  public static abstract class BibliotecaImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return BibliotecaGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service Biblioteca.
   */
  public static final class BibliotecaStub
      extends io.grpc.stub.AbstractAsyncStub<BibliotecaStub> {
    private BibliotecaStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BibliotecaStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BibliotecaStub(channel, callOptions);
    }

    /**
     */
    public void listarLivrosDisponiveis(br.com.biblioteca.grpc.ConsultaLivrosRequest request,
        io.grpc.stub.StreamObserver<br.com.biblioteca.grpc.ListaLivrosResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListarLivrosDisponiveisMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void reservarLivro(br.com.biblioteca.grpc.OperacaoLivroRequest request,
        io.grpc.stub.StreamObserver<br.com.biblioteca.grpc.StatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReservarLivroMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void devolverLivro(br.com.biblioteca.grpc.OperacaoLivroRequest request,
        io.grpc.stub.StreamObserver<br.com.biblioteca.grpc.StatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDevolverLivroMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listarLivrosUsuario(br.com.biblioteca.grpc.ConsultaUsuarioRequest request,
        io.grpc.stub.StreamObserver<br.com.biblioteca.grpc.ListaLivrosResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListarLivrosUsuarioMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service Biblioteca.
   */
  public static final class BibliotecaBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<BibliotecaBlockingStub> {
    private BibliotecaBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BibliotecaBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BibliotecaBlockingStub(channel, callOptions);
    }

    /**
     */
    public br.com.biblioteca.grpc.ListaLivrosResponse listarLivrosDisponiveis(br.com.biblioteca.grpc.ConsultaLivrosRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListarLivrosDisponiveisMethod(), getCallOptions(), request);
    }

    /**
     */
    public br.com.biblioteca.grpc.StatusResponse reservarLivro(br.com.biblioteca.grpc.OperacaoLivroRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReservarLivroMethod(), getCallOptions(), request);
    }

    /**
     */
    public br.com.biblioteca.grpc.StatusResponse devolverLivro(br.com.biblioteca.grpc.OperacaoLivroRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDevolverLivroMethod(), getCallOptions(), request);
    }

    /**
     */
    public br.com.biblioteca.grpc.ListaLivrosResponse listarLivrosUsuario(br.com.biblioteca.grpc.ConsultaUsuarioRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListarLivrosUsuarioMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service Biblioteca.
   */
  public static final class BibliotecaFutureStub
      extends io.grpc.stub.AbstractFutureStub<BibliotecaFutureStub> {
    private BibliotecaFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BibliotecaFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BibliotecaFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.com.biblioteca.grpc.ListaLivrosResponse> listarLivrosDisponiveis(
        br.com.biblioteca.grpc.ConsultaLivrosRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListarLivrosDisponiveisMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.com.biblioteca.grpc.StatusResponse> reservarLivro(
        br.com.biblioteca.grpc.OperacaoLivroRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReservarLivroMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.com.biblioteca.grpc.StatusResponse> devolverLivro(
        br.com.biblioteca.grpc.OperacaoLivroRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDevolverLivroMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<br.com.biblioteca.grpc.ListaLivrosResponse> listarLivrosUsuario(
        br.com.biblioteca.grpc.ConsultaUsuarioRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListarLivrosUsuarioMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LISTAR_LIVROS_DISPONIVEIS = 0;
  private static final int METHODID_RESERVAR_LIVRO = 1;
  private static final int METHODID_DEVOLVER_LIVRO = 2;
  private static final int METHODID_LISTAR_LIVROS_USUARIO = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LISTAR_LIVROS_DISPONIVEIS:
          serviceImpl.listarLivrosDisponiveis((br.com.biblioteca.grpc.ConsultaLivrosRequest) request,
              (io.grpc.stub.StreamObserver<br.com.biblioteca.grpc.ListaLivrosResponse>) responseObserver);
          break;
        case METHODID_RESERVAR_LIVRO:
          serviceImpl.reservarLivro((br.com.biblioteca.grpc.OperacaoLivroRequest) request,
              (io.grpc.stub.StreamObserver<br.com.biblioteca.grpc.StatusResponse>) responseObserver);
          break;
        case METHODID_DEVOLVER_LIVRO:
          serviceImpl.devolverLivro((br.com.biblioteca.grpc.OperacaoLivroRequest) request,
              (io.grpc.stub.StreamObserver<br.com.biblioteca.grpc.StatusResponse>) responseObserver);
          break;
        case METHODID_LISTAR_LIVROS_USUARIO:
          serviceImpl.listarLivrosUsuario((br.com.biblioteca.grpc.ConsultaUsuarioRequest) request,
              (io.grpc.stub.StreamObserver<br.com.biblioteca.grpc.ListaLivrosResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getListarLivrosDisponiveisMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              br.com.biblioteca.grpc.ConsultaLivrosRequest,
              br.com.biblioteca.grpc.ListaLivrosResponse>(
                service, METHODID_LISTAR_LIVROS_DISPONIVEIS)))
        .addMethod(
          getReservarLivroMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              br.com.biblioteca.grpc.OperacaoLivroRequest,
              br.com.biblioteca.grpc.StatusResponse>(
                service, METHODID_RESERVAR_LIVRO)))
        .addMethod(
          getDevolverLivroMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              br.com.biblioteca.grpc.OperacaoLivroRequest,
              br.com.biblioteca.grpc.StatusResponse>(
                service, METHODID_DEVOLVER_LIVRO)))
        .addMethod(
          getListarLivrosUsuarioMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              br.com.biblioteca.grpc.ConsultaUsuarioRequest,
              br.com.biblioteca.grpc.ListaLivrosResponse>(
                service, METHODID_LISTAR_LIVROS_USUARIO)))
        .build();
  }

  private static abstract class BibliotecaBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    BibliotecaBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return br.com.biblioteca.grpc.BibliotecaOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("Biblioteca");
    }
  }

  private static final class BibliotecaFileDescriptorSupplier
      extends BibliotecaBaseDescriptorSupplier {
    BibliotecaFileDescriptorSupplier() {}
  }

  private static final class BibliotecaMethodDescriptorSupplier
      extends BibliotecaBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    BibliotecaMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (BibliotecaGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new BibliotecaFileDescriptorSupplier())
              .addMethod(getListarLivrosDisponiveisMethod())
              .addMethod(getReservarLivroMethod())
              .addMethod(getDevolverLivroMethod())
              .addMethod(getListarLivrosUsuarioMethod())
              .build();
        }
      }
    }
    return result;
  }
}
