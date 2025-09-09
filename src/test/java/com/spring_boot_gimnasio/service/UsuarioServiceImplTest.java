package com.spring_boot_gimnasio.service;

import com.spring_boot_gimnasio.persistence.entity.TipoUsuario;
import com.spring_boot_gimnasio.persistence.entity.Usuario;
import com.spring_boot_gimnasio.persistence.enums.TipoDocumentoEnum;
import com.spring_boot_gimnasio.persistence.repository.IUsuarioRepository;
import com.spring_boot_gimnasio.service.implementation.UsuarioServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalDate;
import java.time.LocalDateTime;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceImplTest {

    @Mock
    private IUsuarioRepository repository;

    @InjectMocks
    private UsuarioServiceImpl service;

    private Usuario usuario;

    @BeforeEach
    void setup() {
        usuario = Usuario.builder()
                .id(1L)
                .email("edgar@gmail.com")
                .numeroDocumento("16132076")
                .password("12345678")
                .nombre("Edgar")
                .apellido("Gonzalez")
                .fechaRegistro(LocalDateTime.now())
                .tipoUsuario(TipoUsuario.builder()
                        .id(1L)
                        .build())
                .tipoDocumento(TipoDocumentoEnum.DNI)
                .telefono(987654321)
                .activo(true)
                .build();
    }
        @Test
        public void testRegistrarUsuario () {
            // Aquí puedes implementar el test para registrar un usuario
            // Por ejemplo, puedes crear un UsuarioRequest y llamar al método registrarUsuario
            // service.registrarUsuario(usuarioRequest);
            // Luego, verifica que el usuario se haya guardado correctamente en el repositorio
            //given
            Usuario usuario = new Usuario();
            //  usuario.set
            //this.pla
        /*     // Given
        Player player = DataProvider.newPlayerMock();

        // When
        this.playerService.save(player);

        // Then
        ArgumentCaptor<Player> playerArgumentCaptor = ArgumentCaptor.forClass(Player.class);
        verify(this.playerRepository).save( any(Player.class) );
        verify(this.playerRepository).save( playerArgumentCaptor.capture() );
        assertEquals(10L, playerArgumentCaptor.getValue().getId());
        assertEquals("Luiz Diaz", playerArgumentCaptor.getValue().getName());
    */
        }

        @DisplayName("Test para registrar un usuario y lanzar excepción por email existente")
        @Test
        public void testRegistrarUsuarioThrowExceptionEmail () {
            //Mockito.when(repository.findByEmail());


        }
    }
