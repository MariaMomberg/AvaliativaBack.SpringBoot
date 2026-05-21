package vidaAluno360.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vidaAluno360.Entity.Tarefas;
public interface TarefasRepository extends JpaRepository<Tarefas, Long>{
}
