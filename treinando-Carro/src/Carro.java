import java.time.LocalDate;

public class Carro {
    String modelo;
    int ano;
    String cor;

    void exibirFichaTecnicaCarro() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Cor: " + cor);
    }

    double calularIdadeDoCarro(){
        int anoAtual = LocalDate.now().getYear();
        return anoAtual - ano;
    }
}
