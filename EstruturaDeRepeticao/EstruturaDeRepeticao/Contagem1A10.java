package flamingo.revisao.basico.exercicios.basico.EstruturaDeRepeticao;

import java.util.Scanner;

public class Contagem1A10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;


        for (int i = 1; i <= 10; i++) {
            System.out.print(i);
            if (i < 10) {
                System.out.print(" ");
            }
        }
    }
}