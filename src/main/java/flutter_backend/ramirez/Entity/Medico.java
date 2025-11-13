package flutter_backend.ramirez.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "medico")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Medico {
    
    @Id
    @Column(name = "MED_Cmp", length = 10)
    private String medCmp;
    
    @Column(name = "MED_Nombre", nullable = false, length = 50)
    private String medNombre;
    
    @Column(name = "MED_Apellidos", nullable = false, length = 100)
    private String medApellidos;
    
    @Column(name = "ESPE_Nombre", nullable = false, length = 50)
    private String espeNombre;
    
    // Relación OneToMany con HistoriaClinica
    @OneToMany(mappedBy = "medico", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<HistoriaClinica> historiasClinicas;
    
    // Constructor sin historias clínicas para creación básica
    public Medico(String medCmp, String medNombre, String medApellidos, String espeNombre) {
        this.medCmp = medCmp;
        this.medNombre = medNombre;
        this.medApellidos = medApellidos;
        this.espeNombre = espeNombre;
    }
}