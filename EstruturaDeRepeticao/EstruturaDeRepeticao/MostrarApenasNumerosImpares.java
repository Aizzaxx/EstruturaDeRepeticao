package flamingo.revisao.basico.exercicios.basico.EstruturaDeRepeticao;

public class MostrarApenasNumerosImpares {
    public static void main(String[] args) {
        int i = 1;

        while (i <= 50) {
            System.out.print(i);
            if (i < 49) {
                System.out.print(" ");
            }
            i += 2;
        }
    }
}