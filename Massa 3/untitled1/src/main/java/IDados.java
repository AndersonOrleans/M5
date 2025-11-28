public interface IDados {
    default String getDados() {
        return null;
    }

    public String getDados(String observacao);
}