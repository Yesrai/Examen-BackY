package flutter_backend.ramirez.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "paciente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Paciente {
    
    @Id
    @Column(name = "PAC_DNI", length = 8)
    private String pacDni;
    
    @Column(name = "PAC_Nombre", nullable = false, length = 50)
    private String pacNombre;
    
    @Column(name = "PAC_Apellido_Paterno", nullable = false, length = 50)
    private String pacApellidoPaterno;
    
    @Column(name = "PAC_Apellido_Materno", nullable = false, length = 50)
    private String pacApellidoMaterno;
    
    @Column(name = "PAC_Direccion", length = 100)
    private String pacDireccion;
    
    @Column(name = "PAC_Telefono", length = 15)
    private String pacTelefono;
    
    // Relación OneToMany con HistoriaClinica
    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<HistoriaClinica> historiasClinicas;
    
    // Constructor sin historias clínicas para creación básica
    public Paciente(String pacDni, String pacNombre, String pacApellidoPaterno, 
                   String pacApellidoMaterno, String pacDireccion, String pacTelefono) {
        this.pacDni = pacDni;
        this.pacNombre = pacNombre;
        this.pacApellidoPaterno = pacApellidoPaterno;
        this.pacApellidoMaterno = pacApellidoMaterno;
        this.pacDireccion = pacDireccion;
        this.pacTelefono = pacTelefono;
    }
}