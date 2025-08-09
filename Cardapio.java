import java.util.ArrayList;
import java.util.List;
import java.text.NumberFormat;
import java.util.Locale;

public class Cardapio {
    private final List<ItemDoCardapio> items = new ArrayList<>();
    private final NumberFormat fmt = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    public void adicionarItemDoCardapio(String nome, double preco) {
        items.add(new ItemDoCardapio(items.size() + 1, nome, preco));
    }

    public void mostraItemDoCardapio(){
        System.out.println("CARDÁPIO");
        for (ItemDoCardapio item : items) {
            System.out.printf("%2d - %-30s %8s%n", item.getId(), item.getNome(), fmt.format(item.getPreco()));
        }
    }

    public ItemDoCardapio getItemDoCardapio(int id) {
        for (ItemDoCardapio item : items) {
            if (item.getId() == id) return item;
        }
        return null;
    }

}
