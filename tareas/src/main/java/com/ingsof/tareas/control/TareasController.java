package com.ingsof.tareas.control;

import com.ingsof.tareas.modelo.Tarea;
import com.ingsof.tareas.repository.TareasRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tareas")
public class TareasController {

    private final TareasRepository tareasRepository;

    public TareasController(TareasRepository tareasRepository) {
        this.tareasRepository = tareasRepository;
    }

    @GetMapping
    public List<Tarea> getTareas() {
        return tareasRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tarea crearTarea(@RequestBody Tarea tarea) {
        return tareasRepository.save(tarea);
    }
}