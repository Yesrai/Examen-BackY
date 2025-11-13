package flutter_backend.ramirez.Repository;

import flutter_backend.ramirez.Entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, String> {
    
    // Métodos de consulta personalizados opcional
    // Buscar por nombre
    Paciente findByPacNombre(String pacNombre);
    
    // Buscar por apellidos
    Paciente findByPacApellidoPaternoAndPacApellidoMaterno(String apellidoPaterno, String apellidoMaterno);
    
    // Verificar si existe un paciente por DNI
    boolean existsByPacDni(String pacDni);
}