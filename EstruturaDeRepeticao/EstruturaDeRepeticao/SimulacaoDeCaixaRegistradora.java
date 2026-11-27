package flamingo.revisao.basico.exercicios.basico.EstruturaDeRepeticao;

public class SimulacaoDeCaixaRegistradora {
    public static void main(String[] args) {

        int quantidadeProdutos = 6;
        double valorProduto = 20;
        double valorTotal = 0;

        for (int i = 0; i < quantidadeProdutos; i++) {
            valorTotal += valorProduto;
        }

        System.out.println("Quantidade de Produtos: " + quantidadeProdutos);
        System.out.println("Valor total: R$ " + valorTotal);
    }
}