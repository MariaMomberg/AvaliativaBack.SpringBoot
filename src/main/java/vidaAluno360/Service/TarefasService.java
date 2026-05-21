package vidaAluno360.Service;
	import lombok.RequiredArgsConstructor;
import vidaAluno360.Entity.Tarefas;
import vidaAluno360.Repository.TarefasRepository;

import org.springframework.stereotype.Service;
	import java.util.List;

	@Service
	@RequiredArgsConstructor
	public class TarefasService {

	    private final TarefasRepository repository;

	    public Tarefas cadastrar(Tarefas tarefas) {
	        return repository.save(tarefas);
	    }

	    public List<Tarefas> listar() {
	        return repository.findAll();
	    }

	    public Tarefas buscarPorId(Long id) {
	        return repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
	    }

	    public Tarefas atualizar(Long id, Tarefas tarefas) {
	        Tarefas existente = buscarPorId(id);

	        existente.setTitulo(tarefas.getTitulo());
	        existente.setDescricao(tarefas.getDescricao());
	        existente.setMateria(tarefas.getMateria());
	        existente.setDataEntrega(tarefas.getDataEntrega());
	        existente.setPrioridade(tarefas.getPrioridade());
	        existente.setStatus(tarefas.getStatus());

	        return repository.save(existente);
	    }

	    public void deletar(Long id) {
	        repository.deleteById(id);
	    }
	}

