package Sistema_De_Compras.Applications;

import Sistema_De_Compras.Enums.StatusPedido;
import Sistema_De_Compras.Entities.Carrinho;
import Sistema_De_Compras.Entities.Cliente;

import java.util.Scanner;

public class Menu {
    Scanner sc = new Scanner(System.in);
    Cliente cliente = new Cliente();
    Carrinho carrinho = new Carrinho(0.0, 1000);

    public void menuPrincipal() {
        System.out.print("Quantos produtos deseja adicionar? ");
        int qtd = sc.nextInt();

        for (int i = 0; i < qtd; i++) {
            System.out.print("Preço do produto " + (i + 1) + ": ");
            carrinho.adicionarProduto(sc.nextDouble());
        }

        System.out.print("Informe seu CPF: ");
        String cpf = sc.next();

        if (cliente.verificarCliente(cpf)) {
            System.out.println("Cliente: " + cliente.getNomeLogado());

            if (cliente.PagamentoAutorizado()) {
                // Se o pagamento passou, o status inicial é AUTORIZADO
                StatusPedido status = StatusPedido.AUTORIZADO;
                System.out.println("Status do Pedido: " + status);

                double frete = carrinho.calcularFrete();

                System.out.println("Valor Produtos: R$ " + carrinho.getValorTotal());
                System.out.println("Frete: R$ " + (frete == 0 ? "Grátis" : frete));
                System.out.println("Total: R$ " + carrinho.calcularValorFinal());

                int numPedido = carrinho.getIdPedidoBase() + cliente.getUsuarioLogado();

                System.out.println("Número do pedido: #" + numPedido);
                System.out.println("Enviando para: " + cliente.getEnderecoLogado());

                // Pedido finalizado com sucesso muda para REALIZADO
                status = StatusPedido.REALIZADO;
                System.out.println("Status Final: " + status);
                System.out.println("Compra realizada com sucesso.");
            } else {
                // Se o pagamento falhou, o status do pedido vai para ENCERRADO
                StatusPedido status = StatusPedido.ENCERRADO;
                System.out.println("Status do Pedido: " + status);
                System.out.println("Pagamento não autorizado.");
                System.out.println("Pedido encerrado.");
            }
        } else {
            System.out.println("CPF não encontrado!");
        }
    }
}