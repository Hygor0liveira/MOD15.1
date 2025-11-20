package main.java.br.ebac.Hygor.UsuarioMeme.Repositórios;

import br.ebac.Hygor.UsuarioMeme.entities.Usuario;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepo extends JpaRepository<Usuario, Long> {
}