package Memelandia.src.main.java.br.ebac.Hygor.Memelandia.Repositórios;

import br.com.ebac.memelandia.entities.CategoriaMeme;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioCategoriaMeme extends JpaRepository<CategoriaMeme, Long> {
}