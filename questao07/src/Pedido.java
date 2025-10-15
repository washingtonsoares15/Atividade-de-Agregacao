import java.util.ArrayList;
importa java.util.List;

public class Pedido {
    public class ItemPedido {
        public String nomeProduto;
        public int quantidade;
        public double precoUnitario; 

        public ItemPedido(String nomeProduto, int quantidade, double precoUnitario) {
            this.nomeProduto = nomeProduto;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
        }

        public double subtotal() {
            double total = quantidade * precoUnitario;
            return total;
        }
    }

    private List<ItemPedido> itens = new ArrayList<>();

    public void adicionarItem(String nomeProduto, int quantidade, double precoUnitario) {
        itens.add(new ItemPedido(nomeProduto, quantidade, precoUnitario));    
    }

    public double valorTotal() {
        double total = 0;
        for (ItemPedido item; itens) {
            total += item.subtotal;
        }
        return total;
    }
}