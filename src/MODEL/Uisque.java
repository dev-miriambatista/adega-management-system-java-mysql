package MODEL;

import UTIL.Layout;

public class Uisque extends Bebida {

    private String tipo; // single malt, blended, bourbon, etc
    private Integer idade;

    public Uisque() {}

    // Construtor sem historia (DadosTeste)
    public Uisque(
    		String nome, 
    		String regiao, 
    		int quantidade,
            double preco, 
            double teor, 
            String tipo, 
            int idade) 
    {
        super(nome, regiao, quantidade, preco, teor, null);
        this.tipo = tipo;
        this.idade = idade;
    }

    // Construtor completo (BebidaService / BebidaFactory)
    public Uisque(
    		String nome, 
    		String regiao, 
    		int quantidade,
            double preco, 
            double teor, 
            String tipo, 
            int idade, 
            String historia) 
    {
        super(nome, regiao, quantidade, preco, teor, historia);
        this.tipo = tipo;
        this.idade = idade;
    }

    public String getTipo() { 
    	return tipo; 
    	}
    public void setTipo(String tipo) { 
    	this.tipo = tipo; 
    	}

    // getSubtipo/setSubtipo delegam para tipo (compatibilidade com DAO)
    @Override public String getSubtipo() { 
    	return tipo; 
    	}
    @Override public void setSubtipo(String subtipo) { 
    	this.tipo = subtipo; 
    	}

    @Override public Integer getIdade() { 
    	return idade; 
    	}

    @Override
    public void setIdade(int idade) {
        if (idade < 0) throw new IllegalArgumentException("Idade não pode ser negativa");
        this.idade = idade;
    }

    @Override public String getCategoria() { 
    	return "UISQUE"; 
    	}

    @Override
    public void exibir() {
        String consumo = classificarConsumo();
        Layout.destaque("🥃 " + getNome());
        Layout.campo("Tipo",    tipo);
        Layout.campo("Idade",   idade + " anos");
        Layout.campo("Região",  getRegiao());
        Layout.campo("Teor",    getTeor() + "%");
        Layout.campo("Preço",   String.format("R$ %.2f", getPreco()));
        Layout.campo("Estoque", getQuantidade() + " garrafa(s)");
        Layout.campo("Consumo", consumo);
    }

    @Override public void servir() {}

    @Override
    public String classificarConsumo() {
        if (idade != null && idade >= 18) return "Premium";
        if (idade != null && idade >= 12) return "Especial";
        return "Standard";
    }

    @Override
    public boolean harmonizaCom(String prato) {
        return prato.toLowerCase().equals("churrasco");
    }

    @Override public int calcularGarrafas(int pessoas) { 
    	// Regra tabela: 1 garrafa / 6 pessoas
    	return Math.max(1, (int) Math.ceil(pessoas / 6.0));
    	}
}