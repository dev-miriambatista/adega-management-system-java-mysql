package MODEL;

import UTIL.Layout;

public class Vinho extends Bebida {

    private String tipo; // tinto, branco, rosé

    public Vinho() {}

    // Construtor sem historia (DadosTeste)
    public Vinho(String nome, String regiao, int quantidade,
                 double preco, double teor, String tipo) {
        super(nome, regiao, quantidade, preco, teor, null);
        this.tipo = tipo;
    }

    // Construtor completo (BebidaService / BebidaFactory)
    public Vinho(String nome, String regiao, int quantidade,
                 double preco, double teor, String tipo, String historia) {
        super(nome, regiao, quantidade, preco, teor, historia);
        this.tipo = tipo;
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    // getSubtipo/setSubtipo delegam para tipo (compatibilidade com DAO)
    @Override public String getSubtipo() { return tipo; }
    @Override public void setSubtipo(String subtipo) { this.tipo = subtipo; }

    @Override public String getCategoria() { return "VINHO"; }

    @Override
    public void exibir() {
        String consumo = classificarConsumo();
        Layout.destaque("🍷 " + getNome());
        Layout.campo("Tipo",    tipo);
        Layout.campo("Região",  getRegiao());
        Layout.campo("Teor",    getTeor() + "%");
        Layout.campo("Preço",   String.format("R$ %.2f", getPreco()));
        Layout.campo("Estoque", getQuantidade() + " garrafa(s)");
        Layout.campo("Consumo", consumo);
    }

    @Override public void servir() {}
    @Override public String classificarConsumo() { return "Moderado"; }
    @Override
    public boolean harmonizaCom(String prato) {
        String p = prato.toLowerCase();
        if (p.equals("carne") || p.equals("ave")) return true;
        if (p.equals("massa")) return true;
        if (p.equals("frutos do mar")) return tipo != null && tipo.equalsIgnoreCase("branco");
        return false;
    }

    @Override public int calcularGarrafas(int pessoas) {
        // Regra: carne e ave = 1 garrafa/2 pessoas; massa e frutos do mar = 1/pessoa
        return Math.max(1, (int) Math.ceil(pessoas / 2.0));
    }
}