package flutter_backend.ramirez.Controller;

import flutter_backend.ramirez.Entity.Medico;
import flutter_backend.ramirez.Service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/medicos")
@CrossOrigin(origins = "*")
public class MedicoController {
    
    @Autowired
    private MedicoService medicoService;
    
    // GET / - Listar todos los médicos
    @GetMapping({"/", ""})
    public ResponseEntity<List<Medico>> listarTodos() {
        try {
            List<Medico> medicos = medicoService.listarTodos();
            if (medicos.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(medicos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // GET /{cmp} - Obtener un médico por CMP
    @GetMapping("/{cmp}")
    public ResponseEntity<Medico> obtenerPorCmp(@PathVariable String cmp) {
        try {
            Optional<Medico> medico = medicoService.buscarPorId(cmp);
            if (medico.isPresent()) {
                return ResponseEntity.ok(medico.get());
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // POST / - Registrar nuevo médico
    @PostMapping("/")
    public ResponseEntity<Medico> registrar(@Valid @RequestBody Medico medico) {
        try {
            // Verificar si el médico ya existe
            if (medicoService.existePorId(medico.getMedCmp())) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }
            Medico nuevoMedico = medicoService.guardar(medico);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoMedico);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    // PUT /{cmp} - Actualizar médico
    @PutMapping("/{cmp}")
    public ResponseEntity<Medico> actualizar(@PathVariable String cmp, 
                                            @Valid @RequestBody Medico medico) {
        try {
            Medico medicoActualizado = medicoService.actualizar(cmp, medico);
            return ResponseEntity.ok(medicoActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // DELETE /{cmp} - Eliminar médico
    @DeleteMapping("/{cmp}")
    public ResponseEntity<Void> eliminar(@PathVariable String cmp) {
        try {
            boolean eliminado = medicoService.eliminar(cmp);
            if (eliminado) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Endpoints adicionales para consultas específicas
    
    // GET /especialidad/{especialidad} - Buscar médicos por especialidad
    @GetMapping("/especialidad/{especialidad}")
    public ResponseEntity<List<Medico>> buscarPorEspecialidad(@PathVariable String especialidad) {
        try {
            List<Medico> medicos = medicoService.buscarPorEspecialidad(especialidad);
            if (medicos.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(medicos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // GET /buscar/nombre/{nombre} - Buscar médicos por nombre
    @GetMapping("/buscar/nombre/{nombre}")
    public ResponseEntity<List<Medico>> buscarPorNombre(@PathVariable String nombre) {
        try {
            List<Medico> medicos = medicoService.buscarPorNombre(nombre);
            if (medicos.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(medicos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // GET /verificar/{cmp} - Verificar si existe un médico
    @GetMapping("/verificar/{cmp}")
    public ResponseEntity<Boolean> verificarExistencia(@PathVariable String cmp) {
        try {
            boolean existe = medicoService.existePorId(cmp);
            return ResponseEntity.ok(existe);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}