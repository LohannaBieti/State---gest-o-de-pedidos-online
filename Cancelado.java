public class Cancelado implements EstadoPedido {
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("O pedido foi cancelado, não é possível pagar.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("O pedido foi cancelado, não é possível enviar.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("O pedido foi cancelado, não é possível entregar.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("O pedido já foi cancelado.");
    }
}
