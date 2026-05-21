package vidaAluno360.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import vidaAluno360.Entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

}
