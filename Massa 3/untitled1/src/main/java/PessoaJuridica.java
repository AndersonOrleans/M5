import java.text.SimpleDateFormat;
import java.util.Date;

public class PessoaJuridica extends Cliente {
    private String cnpj;
    private String inscricaoEstadual;

    public PessoaJuridica(int id, String nome, String celular, String email, Date dataCadastro, String cnpj, String inscricaoEstadual) {
        super(id, nome, celular, email, dataCadastro);
        this.cnpj = cnpj;
        this.inscricaoEstadual = inscricaoEstadual;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getInscricaoEstadual() {
        return inscricaoEstadual;
    }

    public void setInscricaoEstadual(String inscricaoEstadual) {
        this.inscricaoEstadual = inscricaoEstadual;
    }

    @Override
    public String getDados() {
        StringBuilder dados = new StringBuilder();
        dados.append(super.getDados());
        dados.append("CNPJ......................: ").append(cnpj).append("\n");
        dados.append("Inscrição Estadual........: ").append(inscricaoEstadual).append("\n");
        return dados.toString();
    }

    @Override
    public String getDados(String observacao) {
        StringBuilder dados = new StringBuilder();
        dados.append(getDados());
        dados.append("Observação...............: ").append(observacao).append("\n");
        return dados.toString();
    }

    @Override
    public String toString() {
        return super.toString()
                + ", CNPJ: " + cnpj
                + ", Inscrição Estadual: " + inscricaoEstadual;
    }
}