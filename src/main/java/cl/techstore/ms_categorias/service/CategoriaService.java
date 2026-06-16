package cl.techstore.ms_categorias.service;
import cl.techstore.ms_categorias.entity.Categoria;
import cl.techstore.ms_categorias.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class CategoriaService {
    private final CategoriaRepository repository;
    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }
    public List<Categoria> listar() {
        return repository.findAll();
    }
    public Categoria buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }
    public Categoria guardar(Categoria categoria) {
        return repository.save(categoria);
    }
    public Categoria actualizar(Long id, Categoria categoria) {
        categoria.setId(id);
        return repository.save(categoria);
    }
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}