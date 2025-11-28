import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrdemServico {

    private long numero;
    private Date agenda;
    private double desconto;
    private double total;
    private Veiculo veiculo;
    private EStatus eStatus;

    private List<ItemOS> itensOS = new ArrayList<>();

    public OrdemServico(long numero, Date agenda, Veiculo veiculo) {
        this.numero = numero;
        this.agenda = agenda;
        this.veiculo = veiculo;
        this.eStatus = EStatus.ABERTA;
    }


    public void add(ItemOS item) {
        item.setOrdemServicoInterno(this);
        itensOS.add(item);
        veiculo.getCliente().getPontuacao().adicionar(Servico.getPontos());
    }

    public void remove(ItemOS item) {
        itensOS.remove(item);
    }

    // =======================
    //  CÁLCULO DO SERVIÇO
    // =======================
    public double calcularServico() {
        total = 0;

        for (ItemOS item : itensOS) {
            total += item.getValorServico();
        }

        if (desconto > 0) {
            double descontoCalculado = total * (desconto / 100);
            total -= descontoCalculado;
        }

        if (total < 0) {
            total = 0;
        }

        return total;
    }

    // =======================
    //       GETTERS / SETTERS
    // =======================

    public long getNumero() { return numero; }
    public void setNumero(long numero) { this.numero = numero; }

    public Date getAgenda() { return agenda; }
    public void setAgenda(Date agenda) { this.agenda = agenda; }

    public double getDesconto() { return desconto; }
    public void setDesconto(double desconto) { this.desconto = desconto; }

    public Veiculo getVeiculo() { return veiculo; }
    public void setVeiculo(Veiculo veiculo) { this.veiculo = veiculo; }

    public List<ItemOS> getItensOS() { return itensOS; }

    public double getTotal() { return total; }

    public EStatus getStatus() { return eStatus; }
    public void setStatus(EStatus eStatus) { this.eStatus = eStatus; }

    @Override
    public String toString() {
        return "OrdemServico{" +
                "numero=" + numero +
                ", agenda=" + agenda +
                ", veiculo=" + veiculo.getPlaca() +
                '}';
    }
}
