public enum ECategoria {
    PEQUENO("Veículo Pequeno"),
    MEDIO("Veículo Médio"),
    GRANDE("Veículo Grande"),
    MOTO("Motocicleta"),
    PADRAO("Veículo Padrão");

    private final String descricao;

    ECategoria(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}