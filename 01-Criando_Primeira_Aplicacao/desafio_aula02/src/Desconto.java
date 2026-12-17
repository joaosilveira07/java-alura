public class Desconto {
    public static void main(String[] args) {
        double precoOriginal = 199.90;
        double percentualDesconto = 15;
        double valorDesconto = (percentualDesconto / 100.0) * precoOriginal;
        double novoPreco = precoOriginal - valorDesconto;

        System.out.println("Preço original: R$ " + precoOriginal);
        System.out.println("Desconto: R$ " + valorDesconto);
        System.out.println("Preço com desconto: R$ " + novoPreco);
    }
}
