package flutter_backend.ramirez.ServiceImpl;

import flutter_backend.ramirez.Entity.Paciente;
import flutter_backend.ramirez.Repository.PacienteRepository;
import flutter_backend.ramirez.Service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteServiceImpl implements PacienteService {
    
    @Autowired
    private PacienteRepository pacienteRepository;
    
    @Override
    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll();
    }
    
    @Override
    public Optional<Paciente> buscarPorId(String pacDni) {
        return pacienteRepository.findById(pacDni);
    }
    
    @Override
    public Paciente guardar(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }
    
    @Override
    public Paciente actualizar(String pacDni, Paciente paciente) {
        if (pacienteRepository.existsById(pacDni)) {
            paciente.setPacDni(pacDni);
            return pacienteRepository.save(paciente);
        }
        throw new RuntimeException("Paciente no encontrado con DNI: " + pacDni);
    }
    
    @Override
    public boolean eliminar(String pacDni) {
        if (pacienteRepository.existsById(pacDni)) {
            pacienteRepository.deleteById(pacDni);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean existePorId(String pacDni) {
        return pacienteRepository.existsByPacDni(pacDni);
    }
    
    @Override
    public Paciente buscarPorNombre(String pacNombre) {
        return pacienteRepository.findByPacNombre(pacNombre);
    }
    
    @Override
    public Paciente buscarPorApellidos(String apellidoPaterno, String apellidoMaterno) {
        return pacienteRepository.findByPacApellidoPaternoAndPacApellidoMaterno(apellidoPaterno, apellidoMaterno);
    }
}