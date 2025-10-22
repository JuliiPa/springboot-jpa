package com.ingsof.tareas;

import com.ingsof.tareas.modelo.Tarea;
import com.ingsof.tareas.repository.TareasRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TareasControllerIntegrationTest {

    @LocalServerPort
    int port;

    @Autowired
    TestRestTemplate rest;

    @Autowired
    TareasRepository repo;

    @BeforeEach
    void cleanDB() {
        repo.deleteAll();
    }

    @Test
    void listarDebeDevolverListaVaciaAlInicio() {
        var resp = rest.exchange(
                "http://localhost:" + port + "/tareas",
                HttpMethod.GET, null,
                new ParameterizedTypeReference<List<Tarea>>() {});
        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(resp.getBody()).isNotNull().isEmpty();
    }

    @Test
    void crearLuegoListarDebeMostrarUnaTarea() {
        var nueva = new Tarea(null, "terminar el tutorial",
                              "Felicitaciones, has completado la primera parte", false);

        var creada = rest.postForEntity("http://localhost:" + port + "/tareas",
                                        nueva, Tarea.class);

        assertThat(creada.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(creada.getBody()).isNotNull();
        assertThat(creada.getBody().getId()).isNotNull();

        var list = rest.exchange(
                "http://localhost:" + port + "/tareas",
                HttpMethod.GET, null,
                new ParameterizedTypeReference<List<Tarea>>() {});
        assertThat(list.getBody()).hasSize(1);
        assertThat(list.getBody().get(0).getDescripcion()).isEqualTo("terminar el tutorial");
    }
}