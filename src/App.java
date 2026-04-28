//João da Mata
//1261930137

public class App {
      public static int encontrarMaior(int[] numeros) {
        int maior = numeros[0]; 

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
        }

        return maior;
    }
    public static void main(String[] args) {
        int[] valores = {4, 7, 2, 9, 1};

        int maiorValor = encontrarMaior(valores);

        System.out.println("Maior valor: " + maiorValor);
    }
}

