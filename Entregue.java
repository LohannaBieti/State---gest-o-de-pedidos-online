public class Entregue implements EstadoPedido {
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
        System.out.println("O pedido já foi entregue.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Não é possível cancelar um pedido que já foi entregue.");
    }
}
