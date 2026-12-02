package co.edu.ufps.citas;





import java.time.LocalDate;

@Entity
@Table(name="citas")
public class Cita {
     @Id 
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;

     @NotNull
     private Long medicoId;

     @NotBlank 
     private String nombreMedico;


     @NotBlank
     private String documentoPaciente;

     private LocalDate fechaRegistro;

     private LocalDate fechaCita;

     private String estado;

     public Long getId() {
         return id;
     }

     public void setId(Long id) {
         this.id = id;
     }

     public Long getMedicoId() {
         return medicoId;
     }

     public void setMedicoId(Long medicoId) {
         this.medicoId = medicoId;
     }

     public String getNombreMedico() {
         return nombreMedico;
     }

     public void setNombreMedico(String nombreMedico) {
         this.nombreMedico = nombreMedico;
     }

     public String getDocumentoPaciente() {
         return documentoPaciente;
     }

     public void setDocumentoPaciente(String documentoPaciente) {
         this.documentoPaciente = documentoPaciente;
     }

     public LocalDate getFechaRegistro() {
         return fechaRegistro;
     }

     public void setFechaRegistro(LocalDate fechaRegistro) {
         this.fechaRegistro = fechaRegistro;
     }

     public LocalDate getFechaCita() {
         return fechaCita;
     }

     public void setFechaCita(LocalDate fechaCita) {
         this.fechaCita = fechaCita;
     }

     public String getEstado() {
         return estado;
     }

     public void setEstado(String estado) {
         this.estado = estado;
     }



     
}
