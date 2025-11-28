import java.util.ArrayList;
import java.util.List;

public class Modelo {
    private int id;
    private String descricao;
    private List<Veiculo> veiculos;
    private Marca marca;
    private ECategoria eCategoria;
    private Motor motor;


    public Modelo() {
        this.veiculos = new ArrayList<>();
        this.motor = new Motor();
    }

    public Modelo(int id, String descricao, Marca marca, ECategoria eCategoria, int potenciaMotor, ETipoCombustivel tipoCombustivel) {
        this.id = id;
        this.descricao = descricao;
        this.marca = marca;
        this.eCategoria = eCategoria;
        this.veiculos = new ArrayList<>();
        this.motor = new Motor(potenciaMotor, tipoCombustivel);
    }


    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public Marca getMarca() {
        return marca;
    }

    public ECategoria geteCategoria() {
        return eCategoria;
    }

    public Motor getMotor() {
        return motor;
    }

    public List<Veiculo> getVeiculos() {
        return veiculos;
    }

    @Override
    public String toString() {
        return descricao;
    }

}