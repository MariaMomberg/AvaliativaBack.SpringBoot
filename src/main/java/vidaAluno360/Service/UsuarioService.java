package vidaAluno360.Service;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vidaAluno360.Entity.Usuario;
import vidaAluno360.Repository.UsuarioRepository;

@Service
@RequiredArgsConstructor
public class UsuarioService {

		
		private final UsuarioRepository repository; 
		
		private Usuario usuarioLogado; 
		
		public String cadastrar(Usuario usuario) {
			
			Usuario usuarioExistente = repository.findByEmail(usuario.getEmail());
			
			if(usuarioExistente != null) {
				return "Email já cadastrado";
			}
			repository.save(usuario);
			return "Usuário cadastrado";
		}
		
		public String login(Usuario usuario) {
			
			Usuario usuarioBanco = repository.findByEmail(usuario.getEmail());
			
			if(usuarioBanco == null) {
				return "Usuário não encontrado";
			}
			if(!usuarioBanco.getSenha()
					.equals(usuario.getSenha())) {
				
				return "Senha incorrera";
			}
			usuarioLogado = usuarioBanco;
			return "Login realizado";
		}
		
		public Usuario logado() {
			
			return usuarioLogado;
			}
		}

