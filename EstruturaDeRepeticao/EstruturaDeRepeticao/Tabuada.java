package flamingo.revisao.basico.exercicios.basico.EstruturaDeRepeticao;

import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        //for
        //while
        // do while

        //contador = contador + 1
        //contador += 1;
        //contador ++

        Scanner scanner = new Scanner(System.in);

        System.out.print("Qual tabuada você quer ver? ");
        int numeroTabuada = scanner.nextInt();

        for (int numero = 1; numero <= 10; numero++) {
            System.out.println(numeroTabuada + " x " + numero + " = " + (numeroTabuada * numero));
        }

        scanner.close();
    }
}