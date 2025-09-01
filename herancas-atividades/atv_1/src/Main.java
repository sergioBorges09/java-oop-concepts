public class Main {
    public static void main(String[] args) {

        double[] precosCivic = {56000,90000,45000};
        ModeloCarro modelo = new ModeloCarro();
        modelo.setNomeModelo("Civic");
        modelo.setPrecos(precosCivic);

        modelo.exibirInformacoes();

    }
}