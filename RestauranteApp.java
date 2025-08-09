import java.util.Scanner;

public class RestauranteApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Cardapio menu = new Cardapio();
        menu.adicionarItemDoCardapio("X-Burguer", 12.50);
        menu.adicionarItemDoCardapio("X-Salada", 14.00);
        menu.adicionarItemDoCardapio("Porção de Batata", 18.00);
        menu.adicionarItemDoCardapio("Refrigerante 350ml", 5.00);
        menu.adicionarItemDoCardapio("Água 500ml", 3.50);

        boolean rodando = true;
        while (rodando) {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1 - Fazer Pedido");
            System.out.println("2 - Sair");
            System.out.print("Escolha: ");
            int opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do cliente: ");
                    String nomeCliente = sc.nextLine();

                    Pedido pedido = new Pedido(nomeCliente);
                    menu.mostraItemDoCardapio();

                    System.out.println("Digite o número do item (0 para finalizar):");
                    int numItem = sc.nextInt();

                    while (numItem != 0) {
                        ItemDoCardapio item = menu.getItemDoCardapio(numItem);
                        if (item != null) {
                            pedido.adicionarItem(item);
                            System.out.println(item.getNome() + " adicionado!");
                        } else {
                            System.out.println("Número inválido!");
                        }
                        System.out.print("Outro item (0 para finalizar): ");
                        numItem = sc.nextInt();
                    }

                    pedido.MostarResumo();

                    System.out.print("Digite valor recebido: R$ ");
                    double recebido = sc.nextDouble();
                    double troco = recebido - pedido.getValorTotal();
                    System.out.printf("Troco: R$ %.2f%n", troco);

                    break;

                case 2:
                    rodando = false;
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        sc.close();
    }
}
