package com.devsu.clientes.infraestructura.mensajeria;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String INTERCAMBIO = "devsu.exchange";
    public static final String COLA = "cliente.queue";
    public static final String DQL = "devsu.dlq";

    @Bean
    TopicExchange crearIntercambio() {
        return new TopicExchange(INTERCAMBIO);
    }

    @Bean
    Queue crearCola() {
        return QueueBuilder.durable(COLA).withArgument("x-dead-letter-exchange", "").withArgument("x-dead-letter-routing-key", DQL).build();
    }

    @Bean
    Queue crearDql() {
        return new Queue(DQL, true);
    }

    @Bean
    Binding crearEnlace(@Qualifier("crearCola") Queue cola, TopicExchange intercambio) {
        return BindingBuilder.bind(cola).to(intercambio).with("cliente.*");
    }

    @Bean
    JacksonJsonMessageConverter crearConversorMensajes() {
        return new JacksonJsonMessageConverter();
    }

    @Bean
    RabbitTemplate crearPlantillaRabbit(ConnectionFactory fabricaConexiones) {
        var plantilla = new RabbitTemplate(fabricaConexiones);
        plantilla.setMessageConverter(crearConversorMensajes());
        return plantilla;
    }
}