package MODEL;

import UTIL.Layout;

public class Espumante extends Bebida {

    private String classificacao; // brut, demi-sec, extra-dry

    public Espumante() {}

    // Construtor sem historia (DadosTeste)
    public Espumante(String nome, String regiao, int quantidade,
                     double preco, double teor, String classificacao) {
        super(nome, regiao, quantidade, preco, teor, null);
        this.classificacao = classificacao;
    }

    // Construtor completo (BebidaService / BebidaFactory)
    public Espumante(String nome, String regiao, int quantidade,
                     double preco, double teor, String classificacao, String historia) {
        super(nome, regiao, quantidade, preco, teor, historia);
        this.classificacao = classificacao;
    }

    public String getClassificacao() { return classificacao; }
    public void setClassificacao(String classificacao) { this.classificacao = classificacao; }

    // getSubtipo/setSubtipo delegam para classificacao (compatibilidade com DAO)
    @Override public String getSubtipo() { return classificacao; }
    @Override public void setSubtipo(String subtipo) { this.classificacao = subtipo; }

    @Override public String getCategoria() { return "ESPUMANTE"; }

    @Override
    public void exibir() {
        String consumo = classificarConsumo();
        Layout.destaque("🥂 " + getNome());
        Layout.campo("Classificação", classificacao);
        Layout.campo("Região",        getRegiao());
        Layout.campo("Teor",          getTeor() + "%");
        Layout.campo("Preço",         String.format("R$ %.2f", getPreco()));
        Layout.campo("Estoque",       getQuantidade() + " garrafa(s)");
        Layout.campo("Consumo",       consumo);
    }

    @Override public void servir() {}
    @Override public String classificarConsumo() { return "Leve"; }
    @Override
    public boolean harmonizaCom(String prato) {
        String p = prato.toLowerCase();
        return p.equals("frutos do mar") || p.equals("ave") || p.equals("massa");
    }

    @Override public int calcularGarrafas(int pessoas) {
        // Regra tabela: 1 garrafa / 3 pessoas
        return Math.max(1, (int) Math.ceil(pessoas / 3.0));
    }
}