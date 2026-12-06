package com.devsu.clientes.dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ClienteTest {

    private Cliente cliente;

    @BeforeEach
    void prepararCliente() {
        cliente = Cliente.builder()
                .nombre("Jose Lema")
                .genero("Masculino")
                .edad(35)
                .identificacion("1723456789")
                .direccion("Otavalo sn y principal")
                .telefono("098254785")
                .identificadorCliente("cliente-123")
                .contrasena("1234")
                .build();
    }

    @Test
    void clienteNuevoQuedaActivoPorDefecto() {
        assertThat(cliente.getEstado()).isTrue();
        assertThat(cliente.puedeOperar()).isTrue();
    }

    @Test
    void clienteDesactivadoNoPuedeOperar() {
        cliente.desactivar();

        assertThat(cliente.getEstado()).isFalse();
        assertThat(cliente.puedeOperar()).isFalse();
    }

    @Test
    void clienteConEstadoNuloNoPuedeOperar() {
        cliente.setEstado(null);

        assertThat(cliente.puedeOperar()).isFalse();
    }

    @Test
    void clienteHeredaLosDatosDePersona() {
        assertThat(cliente).isInstanceOf(Persona.class);
        assertThat(cliente.getNombre()).isEqualTo("Jose Lema");
        assertThat(cliente.getIdentificacion()).isEqualTo("1723456789");
        assertThat(cliente.getIdentificadorCliente()).isEqualTo("cliente-123");
    }
}
