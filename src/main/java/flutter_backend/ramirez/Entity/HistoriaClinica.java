package flutter_backend.ramirez.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "historia_clinica")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistoriaClinica {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "HIST_Id")
    private Long histId;
    
    @Column(name = "HIST_Fecha_Atencion", nullable = false)
    private LocalDate histFechaAtencion;
    
    @Column(name = "HIST_Diagnostico", nullable = false, columnDefinition = "TEXT")
    private String histDiagnostico;
    
    @Column(name = "HIST_Analisis", columnDefinition = "TEXT")
    private String histAnalisis;
    
    @Column(name = "HIST_Tratamiento", columnDefinition = "TEXT")
    private String histTratamiento;
    
    // Relación ManyToOne con Paciente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PAC_DNI", nullable = false)
    private Paciente paciente;
    
    // Relación ManyToOne con Medico
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MED_Cmp", nullable = false)
    private Medico medico;
    
    // Constructor sin ID para creación
    public HistoriaClinica(LocalDate histFechaAtencion, String histDiagnostico, 
                          String histAnalisis, String histTratamiento, 
                          Paciente paciente, Medico medico) {
        this.histFechaAtencion = histFechaAtencion;
        this.histDiagnostico = histDiagnostico;
        this.histAnalisis = histAnalisis;
        this.histTratamiento = histTratamiento;
        this.paciente = paciente;
        this.medico = medico;
    }
}