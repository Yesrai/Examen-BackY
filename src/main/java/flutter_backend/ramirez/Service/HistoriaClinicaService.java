package flutter_backend.ramirez.Service;

import flutter_backend.ramirez.Entity.HistoriaClinica;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface HistoriaClinicaService {
    
    // Operaciones CRUD básicas
    List<HistoriaClinica> listarTodas();
    
    Optional<HistoriaClinica> buscarPorId(Long histId);
    
    HistoriaClinica guardar(HistoriaClinica historiaClinica);
    
    HistoriaClinica actualizar(Long histId, HistoriaClinica historiaClinica);
    
    boolean eliminar(Long histId);
    
    // Métodos adicionales específicos
    List<HistoriaClinica> buscarPorPaciente(String pacDni);
    
    List<HistoriaClinica> buscarPorMedico(String medCmp);
    
    List<HistoriaClinica> buscarPorFechas(LocalDate fechaInicio, LocalDate fechaFin);
    
    List<HistoriaClinica> buscarPorPacienteYFecha(String pacDni, LocalDate fecha);
    
    List<HistoriaClinica> buscarPorMedicoYFecha(String medCmp, LocalDate fecha);
    
    boolean existePorId(Long histId);
}