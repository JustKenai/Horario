package cl.horario.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HorarioRequestDTO {

    @NotBlank(message = "Ingrese un nombre para el horario")
    private String nombreHorario;

    @NotNull(message = "Debe ingresar una hora de inicio para conveniencia del cliente")
    private LocalDate horaInicio;

    @NotNull(message = "Debe ingresar una hora de fin para conveniencia del cliente")
    private LocalDate horaFin;
}
