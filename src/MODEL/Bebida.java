package MODEL;

public abstract class Bebida {

    private int id;
    private String nome;
    private String regiao;
    private int quantidadeEstoque;
    private double preco;
    private double teorAlcoolico;
    private String historia;

    public Bebida() {}

    public Bebida(String nome, String regiao, int quantidadeEstoque,
                  double preco, double teorAlcoolico, String historia) {
        setNome(nome);
        setRegiao(regiao);
        setQuantidade(quantidadeEstoque);
        setPreco(preco);
        setTeor(teorAlcoolico);
        setHistoria(historia);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        this.nome = nome;
    }

    public String getRegiao() { return regiao; }
    public void setRegiao(String regiao) {
        if (regiao == null || regiao.trim().isEmpty())
            throw new IllegalArgumentException("Região não pode ser vazia.");
        this.regiao = regiao;
    }

    public int getQuantidade() { return quantidadeEstoque; }
    public void setQuantidade(int quantidade) {
        if (quantidade < 0)
            throw new IllegalArgumentException("Quantidade não pode ser negativa");
        this.quantidadeEstoque = quantidade;
    }

    public double getPreco() { return preco; }
    public void setPreco(double preco) {
        if (preco < 0)
            throw new IllegalArgumentException("Preço não pode ser negativo");
        this.preco = preco;
    }

    public double getTeor() { return teorAlcoolico; }
    public void setTeor(double teor) {
        if (teor < 0)
            throw new IllegalArgumentException("Teor alcoólico não pode ser negativo");
        this.teorAlcoolico = teor;
    }

    public String getHistoria() { return historia; }
    public void setHistoria(String historia) { this.historia = historia; }

    // Métodos que todas as bebidas devem implementar
    public abstract String getCategoria();
    public abstract String getSubtipo();
    public abstract void setSubtipo(String subtipo);

    // Idade: só Uisque usa, padrão retorna null
    public Integer getIdade() { return null; }
    public void setIdade(int idade) { /* padrão vazio */ }

    public abstract void exibir();
    public abstract void servir();
    public abstract String classificarConsumo();
    public abstract boolean harmonizaCom(String prato);
    public abstract int calcularGarrafas(int pessoas);
}