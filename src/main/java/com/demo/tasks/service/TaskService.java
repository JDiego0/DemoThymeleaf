package com.demo.tasks.service;

import com.demo.tasks.model.Task;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TaskService {

    private final Map<Long, Task> taskStore = new LinkedHashMap<>();
    private long nextId = 1L;

    public TaskService() {
        // Datos de ejemplo al iniciar
        save(new Task(null, "Revisar documentación de Spring", "Leer la guía oficial de Spring Boot 3.x", Task.Priority.ALTA));
        save(new Task(null, "Configurar base de datos H2", "Agregar dependencia y properties para H2 en memoria", Task.Priority.ALTA));
        save(new Task(null, "Diseñar pantallas de la app", "Crear mockups en Figma para las vistas principales", Task.Priority.MEDIA));
        save(new Task(null, "Escribir pruebas unitarias", "Cubrir al menos el 80% del servicio", Task.Priority.BAJA));

        // Marcar una como completada para mostrar ambos estados
        taskStore.get(1L).setCompleted(true);
    }

    public List<Task> findAll() {
        return new ArrayList<>(taskStore.values());
    }

    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(taskStore.get(id));
    }

    public Task save(Task task) {
        if (task.getId() == null) {
            task.setId(nextId++);
        }
        taskStore.put(task.getId(), task);
        return task;
    }

    public void deleteById(Long id) {
        taskStore.remove(id);
    }

    public void toggleCompleted(Long id) {
        findById(id).ifPresent(task -> task.setCompleted(!task.isCompleted()));
    }

    public long countCompleted() {
        return taskStore.values().stream().filter(Task::isCompleted).count();
    }

    public long countPending() {
        return taskStore.values().stream().filter(t -> !t.isCompleted()).count();
    }
}
