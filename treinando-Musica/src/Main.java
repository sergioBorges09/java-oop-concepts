//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Musica musica1 = new Musica();

        musica1.titulo = "Rainha do Finess";
        musica1.artista = "WIU";
        musica1.anoLancamento = 2025;

        musica1.exibirFichaTecnica();

        musica1.avaliarMusica(3);
        musica1.avaliarMusica(10);
        musica1.avaliarMusica(5);


        System.out.println("Soma das avaliações: " + musica1.somaAvaliacao);
        System.out.println("Numero de avaliações: " + musica1.numAvaliacao);
        System.out.println("Media de avalições e da soma: " + musica1.calcularMedia());
    }
}