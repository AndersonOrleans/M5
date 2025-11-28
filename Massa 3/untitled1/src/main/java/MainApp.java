import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        Servico.setPontos(5);

        List<IDados> lista = new ArrayList<>();

        // ------------------------------------------------------- CORES ---------------------------------------------------------//

        Cor branco = new Cor(1, "Branco");
        Cor azul = new Cor(2, "Azul");


        // -------------------------------------------------------  MARCAS -------------------------------------------------------//

        Marca renault = new Marca(1, "Renault");
        Marca toyota = new Marca(2, "Toyota");


        // ------------------------------------------------------- MODELOS --------------------------------------------------------//

        Modelo sandero = new Modelo(1, "Sandero", renault, ECategoria.PEQUENO, 100, ETipoCombustivel.GASOLINA);
        Modelo corolla = new Modelo(2, "Corolla", toyota, ECategoria.MEDIO, 150, ETipoCombustivel.FLEX);


        // ------------------------------------------------- CLIENTE 1 – Pessoa Física --------------------------------------------//

        PessoaFisica cliente1 = new PessoaFisica(
                1,
                "Anderson Orleans",
                "(48) 98428-5628",
                "anderson@email.com",
                java.sql.Date.valueOf(java.time.LocalDate.now()),
                "079.017.778-48",
                java.sql.Date.valueOf(java.time.LocalDate.of(1990, 5, 7))
        );

        Veiculo veiculo1 = new Veiculo(1, "ABC-1234", "O cliente pediu para não limpar o porta mala.", cliente1, sandero, branco);
        cliente1.adicionarVeiculo(veiculo1);


        // ----------------------------------------------- ORDEM DE SERVIÇO PF ---------------------------------------------------//

        OrdemServico osCliente1 = new OrdemServico(1, new Date(), veiculo1);

        Servico lavagem = new Servico(1, "Lavagem Completa", 100.0, ECategoria.PEQUENO);
        Servico cera = new Servico(2, "Cera", 50.0, ECategoria.PEQUENO);

        ItemOS item1 = new ItemOS(lavagem.getValor(), "Lavagem feita", osCliente1, lavagem);
        ItemOS item2 = new ItemOS(cera.getValor(), "Cera aplicada", osCliente1, cera);

        osCliente1.add(item1);
        osCliente1.add(item2);
        osCliente1.setDesconto(10.0);

        print(osCliente1);


        // ------------------------------------------------ CLIENTE 2 – Pessoa Jurídica ------------------------------------------//

        PessoaJuridica cliente2 = new PessoaJuridica(
                2,
                "Empresa Alpha LTDA",
                "(48) 99999-8888",
                "contato@alpha.com",
                java.sql.Date.valueOf(java.time.LocalDate.now()),
                "12.345.678/0001-55",
                "123.456.789.000"
        );

        Veiculo veiculo2 = new Veiculo(2, "XYZ-9876", "Lavação feita, não foi passado pretinho nas rodas.", cliente2, corolla, azul);
        cliente2.adicionarVeiculo(veiculo2);


        // ----------------------------------------------- ORDEM DE SERVIÇO PJ ---------------------------------------------------//

        OrdemServico osCliente2 = new OrdemServico(2, new Date(), veiculo2);

        ItemOS item3 = new ItemOS(lavagem.getValor(), "Lavagem completa (PJ)", osCliente2, lavagem);
        ItemOS item4 = new ItemOS(cera.getValor(), "Enceramento premium", osCliente2, cera);

        osCliente2.add(item3);
        osCliente2.add(item4);
        osCliente2.setDesconto(5.0);

        print(osCliente2);


        // ---------------------------------------------- RELATÓRIO GERAL --------------------------------------------------------//

        lista.add(cliente1);
        lista.add(cliente2);

        print(lista);
    }


    public static void print(OrdemServico os) {
        System.out.println(ImpressaoOS.impressaoOS(os));
    }

    public static void print(List<IDados> lista) {
        System.out.println(Relatorio.print(lista));
    }

}
