package co.edu.ufps.citas;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CitasClient {

    private final RestClient restClient;

    public CitasClient(@Value("${medico.url}") String catalogoUrl) {
        this.restClient = RestClient.create(catalogoUrl);
    }

    // Llamada síncrona: GET http://localhost:8081/productos/{id}
    public MedicoInfo obtenerMedico(Long id) {
        return restClient.get()
                .uri("/productos/{id}", id)
                .retrieve()
                .body(MedicoInfo.class);
    }
}