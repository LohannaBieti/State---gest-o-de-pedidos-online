public class Enviado implements EstadoPedido{
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("O pagamento já foi realizado.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("O pedido já foi enviado.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("Pedido entregue com sucesso!");
        pedido.setEstado(new Entregue());
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Não é possível cancelar um pedido que já foi enviado.");
    }
}
