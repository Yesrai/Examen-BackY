package flutter_backend.ramirez.Service;

import flutter_backend.ramirez.Entity.Medico;
import java.util.List;
import java.util.Optional;

public interface MedicoService {
    
    // Operaciones CRUD básicas
    List<Medico> listarTodos();
    
    Optional<Medico> buscarPorId(String medCmp);
    
    Medico guardar(Medico medico);
    
    Medico actualizar(String medCmp, Medico medico);
    
    boolean eliminar(String medCmp);
    
    // Métodos adicionales
    boolean existePorId(String medCmp);
    
    List<Medico> buscarPorEspecialidad(String especialidad);
    
    List<Medico> buscarPorNombre(String nombre);
}