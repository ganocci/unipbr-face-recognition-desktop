package br.gov.mma.facerec.service;

import br.gov.mma.facerec.config.AppConfig;
import br.gov.mma.facerec.model.Usuario;
import br.gov.mma.facerec.repo.UsuarioRepository;
import java.io.IOException;
import java.nio.file.*;
import java.util.Comparator;
import java.util.List;

public class UsuarioService {
    private final UsuarioRepository repository = new UsuarioRepository();

    public Usuario cadastrar(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Informe o nome do usuario");
        }
        return repository.save(nome.trim());
    }

    public List<Usuario> listar() {
        return repository.findAll();
    }

    public void excluir(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Usuario invalido para exclusao");
        }
        apagarDiretorioFaces(id);
        repository.deleteById(id);
    }

    private void apagarDiretorioFaces(Long id) {
        Path userDir = Paths.get(AppConfig.FACE_DATA_DIR, "user-" + id);
        if (!Files.exists(userDir)) {
            return;
        }
        try (var walk = Files.walk(userDir)) {
            walk.sorted(Comparator.reverseOrder())
                .forEach(path -> {
                    try {
                        Files.deleteIfExists(path);
                    } catch (IOException e) {
                        throw new RuntimeException("Erro ao excluir arquivos faciais do usuario", e);
                    }
                });
        } catch (IOException e) {
            throw new RuntimeException("Erro ao acessar diretorio de faces do usuario", e);
        }
    }
}
