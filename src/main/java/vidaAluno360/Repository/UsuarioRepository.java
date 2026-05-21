package vidaAluno360.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import vidaAluno360.Entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
	
	Usuario findByEmail(String email);

}

