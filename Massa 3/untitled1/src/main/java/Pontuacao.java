public class Pontuacao {
    private int quantidade;

    public int adicionar(int qtd) {
        quantidade += qtd;
        return quantidade;
    }

    public int subtrair(int qtd) {
        quantidade -= qtd;
        if (quantidade < 0) {
            quantidade = 0;
        }
        return quantidade;
    }

    public int saldo() {
        return quantidade;
    }
}