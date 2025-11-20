package test.java.br.ebac.Hygor.CaterogoriaMeme.Repositórios;

import br.ebac.Hygor.CategoriaMeme.entities.Categoria;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepo extends JpaRepository<Categoria, Long> {
    Categoria findByNome(String nome);
}
