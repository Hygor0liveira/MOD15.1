package Memelandia.src.main.java.br.ebac.Hygor.Memelandia.Repositórios;

import br.com.ebac.memelandia.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioUsuario extends JpaRepository<Usuario, Long> {
}