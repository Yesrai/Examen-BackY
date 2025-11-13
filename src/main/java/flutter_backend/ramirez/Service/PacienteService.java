package flutter_backend.ramirez.Service;

import flutter_backend.ramirez.Entity.Paciente;
import java.util.List;
import java.util.Optional;

public interface PacienteService {
    
    // Operaciones CRUD básicas
    List<Paciente> listarTodos();
    
    Optional<Paciente> buscarPorId(String pacDni);
    
    Paciente guardar(Paciente paciente);
    
    Paciente actualizar(String pacDni, Paciente paciente);
    
    boolean eliminar(String pacDni);
    
    // Métodos adicionales
    boolean existePorId(String pacDni);
    
    Paciente buscarPorNombre(String pacNombre);
    
    Paciente buscarPorApellidos(String apellidoPaterno, String apellidoMaterno);
}