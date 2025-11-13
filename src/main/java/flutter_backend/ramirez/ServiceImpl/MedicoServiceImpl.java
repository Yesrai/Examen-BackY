package flutter_backend.ramirez.ServiceImpl;

import flutter_backend.ramirez.Entity.Medico;
import flutter_backend.ramirez.Repository.MedicoRepository;
import flutter_backend.ramirez.Service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicoServiceImpl implements MedicoService {
    
    @Autowired
    private MedicoRepository medicoRepository;
    
    @Override
    public List<Medico> listarTodos() {
        return medicoRepository.findAll();
    }
    
    @Override
    public Optional<Medico> buscarPorId(String medCmp) {
        return medicoRepository.findById(medCmp);
    }
    
    @Override
    public Medico guardar(Medico medico) {
        return medicoRepository.save(medico);
    }
    
    @Override
    public Medico actualizar(String medCmp, Medico medico) {
        if (medicoRepository.existsById(medCmp)) {
            medico.setMedCmp(medCmp);
            return medicoRepository.save(medico);
        }
        throw new RuntimeException("Médico no encontrado con CMP: " + medCmp);
    }
    
    @Override
    public boolean eliminar(String medCmp) {
        if (medicoRepository.existsById(medCmp)) {
            medicoRepository.deleteById(medCmp);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean existePorId(String medCmp) {
        return medicoRepository.existsByMedCmp(medCmp);
    }
    
    @Override
    public List<Medico> buscarPorEspecialidad(String especialidad) {
        return medicoRepository.findByEspeNombre(especialidad);
    }
    
    @Override
    public List<Medico> buscarPorNombre(String nombre) {
        return medicoRepository.findByMedNombreContaining(nombre);
    }
}