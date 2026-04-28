package REPOSITORY;

import MODEL.Bebida;
import java.util.List;

public interface BebidaRepository {
    int salvar(Bebida bebida);
    List<Bebida> listar();
    void deletar(int id);
    void atualizar(Bebida bebida);
    void atualizarQuantidade(int id, int quantidade);
}
