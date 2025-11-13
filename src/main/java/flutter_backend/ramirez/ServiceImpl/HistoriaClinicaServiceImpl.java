package flutter_backend.ramirez.ServiceImpl;

import flutter_backend.ramirez.Entity.HistoriaClinica;
import flutter_backend.ramirez.Repository.HistoriaClinicaRepository;
import flutter_backend.ramirez.Service.HistoriaClinicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class HistoriaClinicaServiceImpl implements HistoriaClinicaService {
    
    @Autowired
    private HistoriaClinicaRepository historiaClinicaRepository;
    
    @Override
    public List<HistoriaClinica> listarTodas() {
        return historiaClinicaRepository.findAll();
    }
    
    @Override
    public Optional<HistoriaClinica> buscarPorId(Long histId) {
        return historiaClinicaRepository.findById(histId);
    }
    
    @Override
    public HistoriaClinica guardar(HistoriaClinica historiaClinica) {
        return historiaClinicaRepository.save(historiaClinica);
    }
    
    @Override
    public HistoriaClinica actualizar(Long histId, HistoriaClinica historiaClinica) {
        if (historiaClinicaRepository.existsById(histId)) {
            historiaClinica.setHistId(histId);
            return historiaClinicaRepository.save(historiaClinica);
        }
        throw new RuntimeException("Historia clínica no encontrada con ID: " + histId);
    }
    
    @Override
    public boolean eliminar(Long histId) {
        if (historiaClinicaRepository.existsById(histId)) {
            historiaClinicaRepository.deleteById(histId);
            return true;
        }
        return false;
    }
    
    @Override
    public List<HistoriaClinica> buscarPorPaciente(String pacDni) {
        return historiaClinicaRepository.findByPaciente_PacDni(pacDni);
    }
    
    @Override
    public List<HistoriaClinica> buscarPorMedico(String medCmp) {
        return historiaClinicaRepository.findByMedico_MedCmp(medCmp);
    }
    
    @Override
    public List<HistoriaClinica> buscarPorFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        return historiaClinicaRepository.findByHistFechaAtencionBetween(fechaInicio, fechaFin);
    }
    
    @Override
    public List<HistoriaClinica> buscarPorPacienteYFecha(String pacDni, LocalDate fecha) {
        return historiaClinicaRepository.findByPacienteAndFecha(pacDni, fecha);
    }
    
    @Override
    public List<HistoriaClinica> buscarPorMedicoYFecha(String medCmp, LocalDate fecha) {
        return historiaClinicaRepository.findByMedicoAndFecha(medCmp, fecha);
    }
    
    @Override
    public boolean existePorId(Long histId) {
        return historiaClinicaRepository.existsById(histId);
    }
}