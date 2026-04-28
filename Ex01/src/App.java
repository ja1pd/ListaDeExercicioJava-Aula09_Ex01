import java.util.Scanner;

//Nome: João Pedro Bastos Neves
//Matricula: 1261948367

public class App {

    public static void imprimirArray(int[] numeros) {
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        int tamanho;
        int num;

        System.out.print("Insira o tamanho da lista: ");
        tamanho = scanner.nextInt();
        int[] array = new int[tamanho];


        for (int i = 0; i < tamanho; i++) {
            System.out.print("Insira o "+(i+1)+"° Item da Lista:");
            num = scanner.nextInt();
            array[i] = num;
        }

        imprimirArray(array);

        scanner.close();
    }
}
