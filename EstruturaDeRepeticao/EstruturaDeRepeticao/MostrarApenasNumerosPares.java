package flamingo.revisao.basico.exercicios.basico.EstruturaDeRepeticao;

public class MostrarApenasNumerosPares {
    public static void main(String[] args) {
        int i = 1;

        while (i <= 50) {
            if (i % 2 == 0) {
                System.out.print(i);
                if (i < 50) {
                    System.out.print(" ");
                }
            }
            i++;
        }
    }
}