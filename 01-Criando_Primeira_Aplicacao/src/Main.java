public class Main {
    public static void main(String[] args) {
        System.out.println("Esse é o Screen Match!");
        System.out.println("Filme: Avengers: Dooms Day");

        int anoLancamento = 2026;
        System.out.println("Ano de lançamento: " + anoLancamento);
        boolean incluidoNoPlano = false;
        double notaFilme = 8.1;

        double media = (9.2 + 7.0 + 8.3) / 3;
        System.out.println(media);
        String sinopse = "Filme de ação baseado nos quadrinhos da Marvel Comics";
        System.out.println(sinopse);

        int classificacao;
        classificacao = (int) media / 2; // casting explicito
        System.out.println(classificacao);
    }
}