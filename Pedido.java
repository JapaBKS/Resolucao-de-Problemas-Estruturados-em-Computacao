import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final String cliente;
    private final List<ItemDoCardapio> itens = new ArrayList<>();
    private final double taxaServico = 0.10;

    public Pedido(String cliente) {
        this.cliente = cliente;
    }

    public void adicionarItem(ItemDoCardapio item) {
        itens.add(item);
    }

    public double getTotalProdutos(){
        double total = 0;
        for (ItemDoCardapio item : itens) total += item.getPreco();
        return total;
    }

    public double getTaxaServico() {
        return getTotalProdutos() * taxaServico;
    }

    public double getValorTotal(){
        return getTotalProdutos() +  getTaxaServico();
    }

    public void MostarResumo(){
        System.out.println("===== NOTA FISCAL =====");
        System.out.println("Cliente: " + cliente);
        for (ItemDoCardapio item : itens) {
            System.out.printf("%-30s R$ %.2f%n", item.getNome(), item.getPreco());
        }
        System.out.printf("Taxa de Serviço (10%%): R$ %.2f%n", getTaxaServico());
        System.out.printf("Total: R$ %.2f%n", getValorTotal());
    }
}
