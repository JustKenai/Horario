package cl.horario.controller;

import cl.horario.dto.request.HorarioRequestDTO;
import cl.horario.dto.response.HorarioResponseDTO;
import cl.horario.service.HorarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/horario")
@RequiredArgsConstructor
@Tag(name = "Horarios", description = "Operaciones relacionadas con horarios")
public class HorarioController {

    @Autowired
    private final HorarioService horarioService;

    @GetMapping("/{id}")
    @Operation(summary = "Buscar horario", description = "Obtiene buscar un horario con su Id.")
    public ResponseEntity<?> buscar(@PathVariable Long id){
        return ResponseEntity.ok(horarioService.buscarPorId(id));
    }

    @GetMapping
    @Operation(summary = "Buscar todos los horarios", description = "Obtiene una lista con todos sus horarios.")
    public ResponseEntity<?> buscarTodo(){
        return ResponseEntity.ok(horarioService.buscarTodo());
    }

    @PostMapping
    @Operation(summary = "Agregar horario", description = "Obtiene agregar un horario.")
    public ResponseEntity<?> agregar(@Valid @RequestBody HorarioRequestDTO dto) {
        return ResponseEntity.status(201).body(horarioService.guardar(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar horario", description = "Obtiene eliminar horario por Id.")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        if (horarioService.buscarPorId(id).isEmpty()){
            return ResponseEntity.notFound().build();
        }
        horarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar horario", description = "Obtiene actualizar un horario por su Id.")
    public ResponseEntity<HorarioResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody HorarioRequestDTO dto) {
        return horarioService.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
