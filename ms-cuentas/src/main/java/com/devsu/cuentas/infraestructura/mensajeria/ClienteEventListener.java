package com.devsu.cuentas.infraestructura.mensajeria;

import com.devsu.cuentas.aplicacion.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClienteEventListener {

    private final ClienteService servicioClientes;

    @RabbitListener(queues = RabbitConfig.COLA)
    public void recibir(ClienteEvento evento) {
        switch (evento.tipo()) {
            case "cliente.creado", "cliente.actualizado" -> servicioClientes.guardarCliente(evento.convertirADominio());
            case "cliente.eliminado" -> servicioClientes.eliminarCliente(evento.id());
            default -> throw new IllegalArgumentException("Tipo de evento desconocido: " + evento.tipo());
        }
    }
}
