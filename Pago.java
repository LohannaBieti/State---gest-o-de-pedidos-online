public class Pago implements EstadoPedido{
     @Override
    public void pagar(Pedido pedido) {
        System.out.println("O pedido já foi pago.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Pedido enviado com sucesso!");
        pedido.setEstado(new Enviado());
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("O pedido ainda não foi enviado.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido cancelado.");
        pedido.setEstado(new Cancelado());
    }
}
