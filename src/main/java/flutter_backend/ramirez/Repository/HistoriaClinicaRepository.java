package flutter_backend.ramirez.Repository;

import flutter_backend.ramirez.Entity.HistoriaClinica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface HistoriaClinicaRepository extends JpaRepository<HistoriaClinica, Long> {
    
    // Métodos de consulta personalizados
    // Buscar historias clínicas por DNI del paciente
    List<HistoriaClinica> findByPaciente_PacDni(String pacDni);
    
    // Buscar historias clínicas por CMP del médico
    List<HistoriaClinica> findByMedico_MedCmp(String medCmp);
    
    // Buscar historias clínicas por rango de fechas
    List<HistoriaClinica> findByHistFechaAtencionBetween(LocalDate fechaInicio, LocalDate fechaFin);
    
    // Buscar historias clínicas de un paciente en una fecha específica
    @Query("SELECT h FROM HistoriaClinica h WHERE h.paciente.pacDni = :pacDni AND h.histFechaAtencion = :fecha")
    List<HistoriaClinica> findByPacienteAndFecha(@Param("pacDni") String pacDni, @Param("fecha") LocalDate fecha);
    
    // Buscar historias clínicas de un médico en una fecha específica
    @Query("SELECT h FROM HistoriaClinica h WHERE h.medico.medCmp = :medCmp AND h.histFechaAtencion = :fecha")
    List<HistoriaClinica> findByMedicoAndFecha(@Param("medCmp") String medCmp, @Param("fecha") LocalDate fecha);
}