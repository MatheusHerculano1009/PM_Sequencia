import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sequencia {

    public static void main (String [] args){

        Scanner scanner = new Scanner(System.in);
        int tamanhoVetor = scanner.nextInt();
        scanner.nextLine();
        String entrada = scanner.nextLine();
        String[] vetorEntrada = entrada.split(" ");
        List<Integer> lista = converterLista(vetorEntrada);
        int metadeTamanho = tamanhoVetor / 2;
        int maiorSoma = 0;
        for (int i = 1; i <= metadeTamanho; i++){
            int maiorSomaAtual = 0;
            for (int j = 0; j < vetorEntrada.length; j = j + i){
                maiorSomaAtual += lista.get(j);        
            }
            if (maiorSomaAtual > maiorSoma) {
                maiorSoma = maiorSomaAtual;
            }
        }
        System.out.println(maiorSoma);
    }

        public static List<Integer> converterLista(String[] vetor){
            List<Integer> lista = new ArrayList<>();
            int tamanho = vetor.length;
            for (int i = 0; i < tamanho; i++){
                int valorInt = Integer.parseInt(vetor[i]);
                lista.add(valorInt);
            }
            return lista;
    }    
}
