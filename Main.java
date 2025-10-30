public class Main {
     public static void main(String[] args) {
        Pedido pedido = new Pedido();

        System.out.println("Estado inicial do pedido: Novo");

        // Tentando pagar o pedido
        pedido.pagar();

        // Tentando enviar o pedido
        pedido.enviar();

        // Tentando entregar o pedido
        pedido.entregar();

        // Tentando cancelar o pedido
        pedido.cancelar();

        // Tentando fazer ações após o pedido ter sido entregue
        pedido.pagar();
        pedido.enviar();
        pedido.cancelar();
    }
}
