package cl.horario.HorarioTestMock;
import cl.horario.dto.request.HorarioRequestDTO;
import cl.horario.dto.response.HorarioResponseDTO;
import cl.horario.model.Horario;
import cl.horario.repository.HorarioRepository;
import cl.horario.service.HorarioService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class HorarioServiceTest {

    @Mock
    private HorarioRepository repository;

    @InjectMocks
    private HorarioService service;

    @Test
    void deberiaRetornarHorarioCuandoExiste() {
        Horario horario = new Horario(1L, "Clase Spinning", LocalDate.now(), LocalDate.now().plusDays(1));
        when(repository.findById(1L)).thenReturn(Optional.of(horario));

        Optional<HorarioResponseDTO> resultado = service.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Clase Spinning", resultado.get().getNombreHorario());
        verify(repository).findById(1L);
    }

    @Test
    void deberiaGuardarHorario() {
        HorarioRequestDTO dto = new HorarioRequestDTO();
        dto.setNombreHorario("Clase Yoga");
        dto.setHoraInicio(LocalDate.now());
        dto.setHoraFin(LocalDate.now().plusDays(1));

        Horario horario = new Horario(1L, dto.getNombreHorario(), dto.getHoraInicio(), dto.getHoraFin());
        when(repository.save(any(Horario.class))).thenReturn(horario);

        HorarioResponseDTO resultado = service.guardar(dto);

        assertEquals("Clase Yoga", resultado.getNombreHorario());
        verify(repository).save(any(Horario.class));
    }

    @Test
    void deberiaActualizarHorario() {
        Horario existente = new Horario(1L, "Clase Spinning", LocalDate.now(), LocalDate.now().plusDays(1));
        HorarioRequestDTO dto = new HorarioRequestDTO();
        dto.setNombreHorario("Clase Crossfit");
        dto.setHoraInicio(LocalDate.now());
        dto.setHoraFin(LocalDate.now().plusDays(2));

        when(repository.findById(1L)).thenReturn(Optional.of(existente));
        when(repository.save(any(Horario.class))).thenReturn(existente);

        Optional<HorarioResponseDTO> resultado = service.actualizar(1L, dto);

        assertTrue(resultado.isPresent());
        assertEquals("Clase Crossfit", resultado.get().getNombreHorario());
        verify(repository).findById(1L);
        verify(repository).save(any(Horario.class));
    }

    @Test
    void deberiaEliminarHorario() {
        service.eliminar(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    void deberiaBuscarTodosLosHorarios() {
        Horario h1 = new Horario(1L, "Clase Yoga", LocalDate.now(), LocalDate.now().plusDays(1));
        Horario h2 = new Horario(2L, "Clase Crossfit", LocalDate.now(), LocalDate.now().plusDays(2));

        when(repository.findAll()).thenReturn(List.of(h1, h2));

        List<HorarioResponseDTO> resultado = service.buscarTodo();

        assertEquals(2, resultado.size());
        assertEquals("Clase Yoga", resultado.get(0).getNombreHorario());
        verify(repository).findAll();
    }

}
