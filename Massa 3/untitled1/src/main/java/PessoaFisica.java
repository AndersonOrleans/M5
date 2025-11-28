import java.text.SimpleDateFormat;
import java.util.Date;

public class PessoaFisica extends Cliente {
    private String cpf;
    private Date dataNascimento;

    public PessoaFisica(int id, String nome, String celular, String email, Date dataCadastro, String cpf, Date dataNascimento) {
        super(id, nome, celular, email, dataCadastro);
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    @Override
    public String getDados() {
        StringBuilder dados = new StringBuilder();
        dados.append(super.getDados());
        dados.append("CPF.....................: ").append(cpf).append("\n");
        dados.append("Data de nascimento......: ").append(dataNascimento).append("\n");
        return dados.toString();
    }


    @Override
    public String getDados(String observacao) {
        StringBuilder dados = new StringBuilder();
        dados.append(getDados());
        dados.append("Observação..............: ").append(observacao).append("\n");
        return dados.toString();
    }

    @Override
    public String toString() {
        return super.toString() + ", CPF: " + cpf + ", Data de nascimento: ";
    }

}

