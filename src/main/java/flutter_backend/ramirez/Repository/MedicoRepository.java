package flutter_backend.ramirez.Repository;

import flutter_backend.ramirez.Entity.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, String> {
    
    // Métodos de consulta personalizados opcional
    // Buscar médicos por especialidad
    List<Medico> findByEspeNombre(String espeNombre);
    
    // Buscar por nombre
    List<Medico> findByMedNombreContaining(String medNombre);
    
    // Verificar si existe un médico por CMP
    boolean existsByMedCmp(String medCmp);
}