import java.util.List;

public class Relatorio {

    public static String print(Cliente cliente) {
        if (cliente instanceof PessoaFisica pf) {

            StringBuilder clpf = new StringBuilder();

            clpf.append("\n=======================================================\n");
            clpf.append("                 DADOS PESSOA FÍSICA                   \n");
            clpf.append("=======================================================\n");

            clpf.append(pf.getDados());
            clpf.append("Pontuação acumulada.....: ").append(pf.getPontuacao().saldo()).append("\n");

            clpf.append("\n=======================================================\n");
            clpf.append("               VEÍCULOS DA PESSOA FÍSICA\n");
            clpf.append("=======================================================\n");

            for (Veiculo v : pf.getVeiculos()) {
                clpf.append(v.getDados()).append("\n");
            }

            return clpf.toString();


        } else if (cliente instanceof PessoaJuridica pj) {

            StringBuilder clpj = new StringBuilder();

            clpj.append("\n=======================================================\n");
            clpj.append("                 DADOS PESSOA JURÍDICA\n");
            clpj.append("=======================================================\n");

            clpj.append(pj.getDados());
            clpj.append("Pontuação acumulada.....: ").append(pj.getPontuacao().saldo()).append("\n");

            clpj.append("\n=======================================================\n");
            clpj.append("               VEÍCULOS DA PESSOA JURÍDICA\n");
            clpj.append("=======================================================\n");

            for (Veiculo v : pj.getVeiculos()) {
                clpj.append(v.getDados()).append("\n");
            }

            return clpj.toString();
        }

        return "";
    }


    public static String print(List<IDados> lista) {

        StringBuilder lrl = new StringBuilder();

        lrl.append("\n============================================================================================================\n");
        lrl.append("                                         RELATÓRIO GERAL\n");
        lrl.append("============================================================================================================\n\n");

        for (IDados dado : lista) {
            if (dado instanceof Cliente c) {
                lrl.append(print(c));
                lrl.append("\n-------------------------------------------------------------\n");
            }
        }

        return lrl.toString();
    }
}
