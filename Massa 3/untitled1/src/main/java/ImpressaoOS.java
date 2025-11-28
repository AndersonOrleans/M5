import java.text.SimpleDateFormat;

public class ImpressaoOS {

    public static String impressaoOS(OrdemServico os) {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        StringBuilder impressao = new StringBuilder();

        impressao.append("\n============================================================================================================\n");
        impressao.append("                                    ORDEM DE SERVIÇO DA LAVAÇÃO - N° ")
                .append(os.getNumero())
                .append("\n");
        impressao.append("============================================================================================================\n");
        impressao.append("Data: ").append(sdf.format(os.getAgenda())).append("\n");
        impressao.append("Status: ").append(os.getStatus()).append("\n");
        impressao.append("Cliente: ").append(os.getVeiculo().getCliente().getNome()).append("\n");
        impressao.append("Veículo (Placa): ").append(os.getVeiculo().getPlaca()).append("\n");
        impressao.append("Modelo: ").append(os.getVeiculo().getModelo().getDescricao()).append("\n");
        impressao.append("================================================\n");
        impressao.append("ITEM   DESCRICAO                        VALOR\n");
        impressao.append("================================================\n");

        int i = 0;
        for (ItemOS item : os.getItensOS()) {
            String linha = String.format(
                    "%-6d %-28s %10.2f",
                    ++i,
                    item.getServico().getDescricao(),
                    item.getValorServico()
            );

            impressao.append(linha).append("\n");
        }

        impressao.append("================================================\n");
        impressao.append(
                String.format("SUBTOTAL:%37.2f\n", os.calcularServico() + os.getDesconto())
        );

        impressao.append(
                String.format("DESCONTO:%37.2f\n", os.getDesconto())
        );
        impressao.append("================================================\n");

        impressao.append(
                String.format("Total:%40.2f\n", os.calcularServico())
        );


        return impressao.toString();
    }
}
