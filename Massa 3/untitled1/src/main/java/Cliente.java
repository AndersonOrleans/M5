import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public abstract class Cliente implements IDados {
    protected int id;
    protected String nome;
    protected String celular;
    protected String email;
    protected Date dataCadastro;

    protected Pontuacao pontuacao;
    protected List<Veiculo> veiculos;

    public Cliente() {
        this.pontuacao = new Pontuacao();
        this.veiculos = new ArrayList<>();
    }

    public Cliente(int id, String nome, String celular, String email, Date dataCadastro) {
        this.id = id;
        this.nome = nome;
        this.celular = celular;
        this.email = email;
        this.dataCadastro = dataCadastro;
        this.pontuacao = new Pontuacao();
        this.veiculos = new ArrayList<>();
    }

    public void adicionarVeiculo(Veiculo veiculo) {
        veiculos.add(veiculo);
        veiculo.setCliente(this);
    }

    public void removerVeiculo(Veiculo veiculo) {
        veiculos.remove(veiculo);
        veiculo.setCliente(null);
    }

    public Pontuacao getPontuacao() {
        return pontuacao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Veiculo> getVeiculos() {
        return veiculos;
    }

    public void setVeiculos(List<Veiculo> veiculos) {
        this.veiculos = veiculos;
    }

    public Date getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(Date dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String getDados() {
        StringBuilder dados = new StringBuilder();
        dados.append("ID......................: ").append(id).append("\n");
        dados.append("Nome....................: ").append(nome).append("\n");
        dados.append("Celular.................: ").append(celular).append("\n");
        dados.append("E-mail..................: ").append(email).append("\n");
        dados.append("Data de cadastro........: ").append(dataCadastro).append("\n");
        return dados.toString();
    }

    @Override
    public String getDados(String observacao) {
        return getDados() + "Observação..............: " + observacao + "\n";
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", celular='" + celular + '\'' +
                ", email='" + email + '\'' +
                ", dataCadastro=" + dataCadastro +
                ", pontuacao=" + pontuacao +
                ", veiculos=" + veiculos +
                '}';
    }
}

