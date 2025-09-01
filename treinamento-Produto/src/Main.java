public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto();

        produto1.setNome("Mirinho");
        produto1.setPreco(200);

        produto1.aplicarDesconto(300);

        produto1.exibirInfo();
    }
}