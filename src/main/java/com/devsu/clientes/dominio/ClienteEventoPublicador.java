package com.devsu.clientes.dominio;

/**
 * Puerto de salida para notificar a otros microservicios los cambios de un cliente.
 * Los valores de las constantes se usan como claves de enrutamiento ("cliente.*").
 */
public interface ClienteEventoPublicador {

    String CLIENTE_CREADO = "cliente.creado";
    String CLIENTE_ACTUALIZADO = "cliente.actualizado";
    String CLIENTE_ELIMINADO = "cliente.eliminado";

    void publicar(String tipoEvento, Cliente cliente);
}
