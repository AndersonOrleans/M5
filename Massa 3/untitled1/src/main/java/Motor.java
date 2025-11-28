public class Motor {
    private int potencia;
    private ETipoCombustivel tipoCombustivel;


    public Motor() {
        this.potencia = 0;
        this.tipoCombustivel = ETipoCombustivel.GASOLINA;
    }

    // Construtor com parâmetros
    public Motor(int potencia, ETipoCombustivel tipoCombustivel) {
        this.potencia = potencia;
        this.tipoCombustivel = tipoCombustivel;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public ETipoCombustivel getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(ETipoCombustivel tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }
}