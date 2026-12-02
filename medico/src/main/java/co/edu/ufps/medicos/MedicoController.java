package co.edu.ufps.medicos;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;

@RestController 
@RequestMapping("/medicos")
public class MedicoController {
      private final MedicoRepository repositorio;

    public MedicoController(MedicoRepository repositorio) {
        this.repositorio = repositorio;
    }
    
    // GET /productos
    @GetMapping
    public List<Medico> listar() {
        return repositorio.findAll();
    }
    
    // GET /productos/1
    @GetMapping("/{id}")
    public Medico obtener(@PathVariable("id") Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto " + id + " no encontrado"));
    }

    // POST /productos
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Medico crear(@Valid @RequestBody Medico medico) {
        medico.setId(null);
        return repositorio.save(medico);
    }

    // PUT /productos/1
    @PutMapping("/{id}")
    public Medico actualizar(@PathVariable("id") Long id, @Valid @RequestBody Medico datos) {
        Medico medico = obtener(id);
        medico.setNombre(datos.getNombre());
        medico.setEspecialidad(datos.getEspecialidad());
        medico.setCuposDisponibles(datos.getCuposDisponibles());
        return repositorio.save(medico);
    }

    // DELETE /productos/1
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable("id") Long id) {
        repositorio.delete(obtener(id));
    }
}
