public class Main {
    public static void main(String[] args) {
        Pedido p = new pedido();

        p.adicionarItem("Notebook", 3, 2000)
        p.adicionarItem("Nobreak", 2, 400)

        System.out.println("O valor total do pedido é: " + pedido.valorTotal());
    }
}
