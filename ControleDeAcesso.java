public class ControleDeAcesso {
    public static void main(String[] args) {
        int Idade = 17;

        boolean AcessoTotal = Idade >=20;
        boolean AcessoParcial = Idade >= 17;
        boolean AcessoNegado = Idade < 15;

        if (AcessoTotal) {
            System.out.println("Acesso Total");
        } else if (AcessoParcial) {
            System.out.println("Acesso Parcial");
        } else {
            System.out.println("Acesso Negado");
        }
    }
}