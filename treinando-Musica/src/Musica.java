public class Musica {
    String titulo;
    String artista;
    int anoLancamento;
    int avaliacao;
    int numAvaliacao;
    int somaAvaliacao;

    void exibirFichaTecnica(){
        System.out.println("Titulo da musica: " + titulo);
        System.out.println("Nome do artista: " + artista);
        System.out.println("Lançamento da musica: " + anoLancamento);
    }

    void avaliarMusica(double nota){
        somaAvaliacao += nota;
        System.out.println("Avaliado com sucesso: " + somaAvaliacao);
        numAvaliacao++;
    }

    double calcularMedia(){
        return somaAvaliacao / numAvaliacao;
    }
}
