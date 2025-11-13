package flutter_backend.ramirez.Controller;

import flutter_backend.ramirez.Entity.Paciente;
import flutter_backend.ramirez.Service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin(origins = "*")
public class PacienteController {
    
    @Autowired
    private PacienteService pacienteService;
    
    // GET / - Listar todos los pacientes
    @GetMapping({"/", ""})
    public ResponseEntity<List<Paciente>> listarTodos() {
        try {
            List<Paciente> pacientes = pacienteService.listarTodos();
            if (pacientes.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(pacientes);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // GET /{dni} - Obtener un paciente por DNI
    @GetMapping("/{dni}")
    public ResponseEntity<Paciente> obtenerPorDni(@PathVariable String dni) {
        try {
            Optional<Paciente> paciente = pacienteService.buscarPorId(dni);
            if (paciente.isPresent()) {
                return ResponseEntity.ok(paciente.get());
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // POST / - Registrar nuevo paciente
    @PostMapping("/")
    public ResponseEntity<Paciente> registrar(@Valid @RequestBody Paciente paciente) {
        try {
            // Verificar si el paciente ya existe
            if (pacienteService.existePorId(paciente.getPacDni())) {
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }
            Paciente nuevoPaciente = pacienteService.guardar(paciente);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoPaciente);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    // PUT /{dni} - Actualizar paciente
    @PutMapping("/{dni}")
    public ResponseEntity<Paciente> actualizar(@PathVariable String dni, 
                                              @Valid @RequestBody Paciente paciente) {
        try {
            Paciente pacienteActualizado = pacienteService.actualizar(dni, paciente);
            return ResponseEntity.ok(pacienteActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // DELETE /{dni} - Eliminar paciente
    @DeleteMapping("/{dni}")
    public ResponseEntity<Void> eliminar(@PathVariable String dni) {
        try {
            boolean eliminado = pacienteService.eliminar(dni);
            if (eliminado) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Endpoints adicionales para consultas específicas
    
    // GET /buscar/nombre/{nombre} - Buscar paciente por nombre
    @GetMapping("/buscar/nombre/{nombre}")
    public ResponseEntity<Paciente> buscarPorNombre(@PathVariable String nombre) {
        try {
            Paciente paciente = pacienteService.buscarPorNombre(nombre);
            if (paciente != null) {
                return ResponseEntity.ok(paciente);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // GET /buscar/apellidos?paterno=...&materno=... - Buscar por apellidos
    @GetMapping("/buscar/apellidos")
    public ResponseEntity<Paciente> buscarPorApellidos(
            @RequestParam("paterno") String apellidoPaterno,
            @RequestParam("materno") String apellidoMaterno) {
        try {
            Paciente paciente = pacienteService.buscarPorApellidos(apellidoPaterno, apellidoMaterno);
            if (paciente != null) {
                return ResponseEntity.ok(paciente);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    // GET /verificar/{dni} - Verificar si existe un paciente
    @GetMapping("/verificar/{dni}")
    public ResponseEntity<Boolean> verificarExistencia(@PathVariable String dni) {
        try {
            boolean existe = pacienteService.existePorId(dni);
            return ResponseEntity.ok(existe);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}