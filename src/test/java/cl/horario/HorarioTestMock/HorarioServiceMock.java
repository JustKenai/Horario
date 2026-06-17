package cl.horario.HorarioTestMock;
import cl.horario.dto.request.HorarioRequestDTO;
import cl.horario.dto.response.HorarioResponseDTO;
import cl.horario.model.Horario;
import java.time.LocalDate;

public class HorarioServiceMock {

    public static Horario crearHorario(Long id, String nombre, LocalDate inicio, LocalDate fin) {
        return new Horario(id, nombre, inicio, fin);
    }

    public static HorarioRequestDTO crearHorarioRequest(String nombre, LocalDate inicio, LocalDate fin) {
        HorarioRequestDTO dto = new HorarioRequestDTO();
        dto.setNombreHorario(nombre);
        dto.setHoraInicio(inicio);
        dto.setHoraFin(fin);
        return dto;
    }

    public static HorarioResponseDTO crearHorarioResponse(Long id, String nombre, LocalDate inicio, LocalDate fin) {
        return new HorarioResponseDTO(id, nombre, inicio, fin);
    }
}
