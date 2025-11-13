package flutter_backend.ramirez.Controller;

import flutter_backend.ramirez.Entity.HistoriaClinica;
import flutter_backend.ramirez.Service.HistoriaClinicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/historias")
@CrossOrigin(origins = "*")
public class HistoriaClinicaController {
    
    @Autowired
    private HistoriaClinicaService historiaClinicaService;
    
    // GET / - Listar todas las historias clínicas
    @GetMapping({"/", ""})
    public ResponseEntity<List<HistoriaClinica>> listarTodas() {
        try {
            List<HistoriaClinica> historias = historiaClinicaService.listarTodas();
            if (historias.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(historias);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // GET /{id} - Obtener una historia clínica por ID
    @GetMapping("/{id}")
    public ResponseEntity<HistoriaClinica> obtenerPorId(@PathVariable Long id) {
        try {
            Optional<HistoriaClinica> historia = historiaClinicaService.buscarPorId(id);
            if (historia.isPresent()) {
                return ResponseEntity.ok(historia.get());
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // POST / - Registrar nueva historia clínica
    @PostMapping("/")
    public ResponseEntity<HistoriaClinica> registrar(@Valid @RequestBody HistoriaClinica historiaClinica) {
        try {
            HistoriaClinica nuevaHistoria = historiaClinicaService.guardar(historiaClinica);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaHistoria);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    // PUT /{id} - Actualizar historia clínica
    @PutMapping("/{id}")
    public ResponseEntity<HistoriaClinica> actualizar(@PathVariable Long id, 
                                                     @Valid @RequestBody HistoriaClinica historiaClinica) {
        try {
            HistoriaClinica historiaActualizada = historiaClinicaService.actualizar(id, historiaClinica);
            return ResponseEntity.ok(historiaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // DELETE /{id} - Eliminar historia clínica
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            boolean eliminado = historiaClinicaService.eliminar(id);
            if (eliminado) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Endpoints adicionales para consultas específicas
    
    // GET /paciente/{dni} - Obtener historias de un paciente
    @GetMapping("/paciente/{dni}")
    public ResponseEntity<List<HistoriaClinica>> obtenerPorPaciente(@PathVariable String dni) {
        try {
            List<HistoriaClinica> historias = historiaClinicaService.buscarPorPaciente(dni);
            if (historias.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(historias);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // GET /medico/{cmp} - Obtener historias de un médico
    @GetMapping("/medico/{cmp}")
    public ResponseEntity<List<HistoriaClinica>> obtenerPorMedico(@PathVariable String cmp) {
        try {
            List<HistoriaClinica> historias = historiaClinicaService.buscarPorMedico(cmp);
            if (historias.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(historias);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // GET /fechas?inicio=yyyy-mm-dd&fin=yyyy-mm-dd - Obtener historias por rango de fechas
    @GetMapping("/fechas")
    public ResponseEntity<List<HistoriaClinica>> obtenerPorFechas(
            @RequestParam("inicio") String fechaInicio,
            @RequestParam("fin") String fechaFin) {
        try {
            LocalDate inicio = LocalDate.parse(fechaInicio);
            LocalDate fin = LocalDate.parse(fechaFin);
            List<HistoriaClinica> historias = historiaClinicaService.buscarPorFechas(inicio, fin);
            if (historias.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(historias);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
}