public class Novo implements EstadoPedido{
    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pagamento realizado com sucesso!");
        pedido.setEstado(new Pago());
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("O pedido ainda não foi pago.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("O pedido ainda não foi pago.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido cancelado.");
        pedido.setEstado(new Cancelado());
    }
}
