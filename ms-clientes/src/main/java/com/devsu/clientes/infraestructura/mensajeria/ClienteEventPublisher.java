package com.devsu.clientes.infraestructura.mensajeria;

import com.devsu.clientes.dominio.Cliente;
import com.devsu.clientes.dominio.ClienteEventoPublicador;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class ClienteEventPublisher implements ClienteEventoPublicador {
    private final RabbitTemplate plantillaRabbit;

    @Override
    public void publicar(String tipoEvento, Cliente cliente) {
        // Se arma el mensaje ahora, con los datos tal como quedaron en esta operación
        Map<String, Object> mensaje = Map.of(
                "clienteId", cliente.getIdentificadorCliente(),
                "id", cliente.getIdentificador(),
                "nombre", cliente.getNombre(),
                "estado", cliente.getEstado(),
                "tipo", tipoEvento);

        // Solo se envia si la transacción se confirma; si hay rollback no se publica nada
        if (TransactionSynchronizationManager.isSynchronizationActive()) {
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    enviar(tipoEvento, mensaje);
                }
            });
        } else {
            enviar(tipoEvento, mensaje);
        }
    }

    private void enviar(String tipoEvento, Map<String, Object> mensaje) {
        plantillaRabbit.convertAndSend(RabbitConfig.INTERCAMBIO, tipoEvento, mensaje);
    }
}
