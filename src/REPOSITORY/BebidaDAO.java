package REPOSITORY;

import MODEL.*;
import UTIL.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BebidaDAO implements BebidaRepository {

    @Override
    public int salvar(Bebida bebida) {
        String sql = "INSERT INTO bebida " +
                "(nome, tipo, subtipo, regiao, quantidade_estoque, preco, teor_alcoolico, historia, idade) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            preencherStatementBebida(stmt, bebida);

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    bebida.setId(id);
                    return id;
                }
            }

            return -1;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar bebida no banco: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Bebida> listar() {
        List<Bebida> lista = new ArrayList<>();

        String sql = "SELECT id, nome, tipo, subtipo, regiao, quantidade_estoque, " +
                     "preco, teor_alcoolico, historia, idade FROM bebida ORDER BY id DESC";

        try (Connection conexao = Conexao.conectar();
             Statement stmt = conexao.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Bebida bebida = construirBebidaDoResultSet(rs);
                lista.add(bebida);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar bebidas do banco: " + e.getMessage(), e);
        }

        return lista;
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM bebida WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar bebida: " + e.getMessage(), e);
        }
    }

    @Override
    public void atualizar(Bebida bebida) {
        String sql = "UPDATE bebida SET nome=?, tipo=?, subtipo=?, regiao=?, " +
                     "quantidade_estoque=?, preco=?, teor_alcoolico=?, historia=?, idade=? " +
                     "WHERE id=?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            preencherStatementBebida(stmt, bebida);
            stmt.setInt(10, bebida.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar bebida: " + e.getMessage(), e);
        }
    }

    @Override
    public void atualizarQuantidade(int id, int quantidade) {
        String sql = "UPDATE bebida SET quantidade_estoque = ? WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, quantidade);
            stmt.setInt(2, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar quantidade: " + e.getMessage(), e);
        }
    }

    // 🔥 MÉTODO LIMPO (SEM instanceof)
    private void preencherStatementBebida(PreparedStatement stmt, Bebida bebida) throws SQLException {
        stmt.setString(1, bebida.getNome());
        stmt.setString(2, bebida.getCategoria());
        stmt.setString(3, bebida.getSubtipo());
        stmt.setString(4, bebida.getRegiao());
        stmt.setInt(5, bebida.getQuantidade());
        stmt.setDouble(6, bebida.getPreco());
        stmt.setDouble(7, bebida.getTeor());
        stmt.setString(8, bebida.getHistoria());
        stmt.setObject(9, bebida.getIdade()); // aceita null
    }

    // 🔥 AQUI AINDA PODE USAR SWITCH (OK)
    private Bebida construirBebidaDoResultSet(ResultSet rs) throws SQLException {
        String tipo = rs.getString("tipo");

        Bebida bebida;

        switch (tipo.toUpperCase()) {
            case "VINHO":
                bebida = new Vinho();
                break;
            case "ESPUMANTE":
                bebida = new Espumante();
                break;
            case "UISQUE":
                bebida = new Uisque();
                break;
            default:
                throw new RuntimeException("Tipo desconhecido: " + tipo);
        }

        bebida.setId(rs.getInt("id"));
        bebida.setNome(rs.getString("nome"));
        bebida.setRegiao(rs.getString("regiao"));
        bebida.setQuantidade(rs.getInt("quantidade_estoque"));
        bebida.setPreco(rs.getDouble("preco"));
        bebida.setTeor(rs.getDouble("teor_alcoolico"));
        bebida.setHistoria(rs.getString("historia"));

        // 🔥 POLIMORFISMO
        bebida.setSubtipo(rs.getString("subtipo"));

        Integer idade = rs.getObject("idade", Integer.class);
        if (idade != null) {
            bebida.setIdade(idade);
        }

        return bebida;
    }
}