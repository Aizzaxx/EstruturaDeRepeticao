package flamingo.revisao.basico.exercicios.basico.EstruturaDeRepeticao;

import java.util.Scanner;

public class SomarNumerosDe1A100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;


        for (int i = 1; i <= 100; i++) {
            System.out.print(i);
            if (i < 100) {
                System.out.print(" ");
            }
        }
    }
}