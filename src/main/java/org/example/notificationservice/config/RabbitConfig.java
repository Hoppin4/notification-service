package org.example.notificationservice.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.amqp.rabbit.core.RabbitTemplate;


@Configuration
public class RabbitConfig {

    public static final String EXCHANGE_NAME = "notification.exchange";

    public static final String EMAIL_QUEUE = "email.queue";
    public static final String SMS_QUEUE = "sms.queue";
    public static final String PUSH_QUEUE = "push.queue";
    public static final String RETRY_QUEUE = "push.retry.queue";
    public static final String DEAD_QUEUE = "push.dead.queue";
    public static final String RETRY_EXCHANGE = "notification.retry.exchange";

    public static final String DEAD_EXCHANGE = "notification.dead.exchange";

    public static final String EMAIL_ROUTING_KEY = "notification.email";
    public static final String SMS_ROUTING_KEY = "notification.sms";
    public static final String PUSH_ROUTING_KEY = "notification.push";

    @Bean
    public MessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }


    @Bean
    public RabbitTemplate rabbitTemplate(
            ConnectionFactory connectionFactory,
            MessageConverter messageConverter) {

        RabbitTemplate rabbitTemplate =
                new RabbitTemplate(connectionFactory);

        rabbitTemplate.setMessageConverter(messageConverter);

        return rabbitTemplate;
    }

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory,
            MessageConverter messageConverter) {

        SimpleRabbitListenerContainerFactory factory =
                new SimpleRabbitListenerContainerFactory();

        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(messageConverter);

        return factory;
    }

    @Bean
    public DirectExchange notificationExchange() {
        return new DirectExchange(EXCHANGE_NAME);
    }


    @Bean
    public Queue emailQueue() {
        return new Queue(EMAIL_QUEUE, true);
    }


    @Bean
    public Queue smsQueue() {
        return new Queue(SMS_QUEUE, true);
    }


    @Bean
    public Queue pushQueue() {
        return new Queue(PUSH_QUEUE, true);
    }


    @Bean
    public Binding emailBinding(
            Queue emailQueue,
            DirectExchange notificationExchange) {

        return BindingBuilder
                .bind(emailQueue)
                .to(notificationExchange)
                .with(EMAIL_ROUTING_KEY);
    }


    @Bean
    public Binding smsBinding(
            Queue smsQueue,
            DirectExchange notificationExchange) {

        return BindingBuilder
                .bind(smsQueue)
                .to(notificationExchange)
                .with(SMS_ROUTING_KEY);
    }


    @Bean
    public Binding pushBinding(
            Queue pushQueue,
            DirectExchange notificationExchange) {

        return BindingBuilder
                .bind(pushQueue)
                .to(notificationExchange)
                .with(PUSH_ROUTING_KEY);
    }

    @Bean
    public DirectExchange pushExchange(){
        return new DirectExchange(EXCHANGE_NAME);
    }


    @Bean
    public DirectExchange retryExchange(){
        return new DirectExchange(RETRY_EXCHANGE);
    }


    @Bean
    public DirectExchange deadExchange(){
        return new DirectExchange(DEAD_EXCHANGE);
    }

    @Bean
    public Queue retryQueue(){

        return QueueBuilder
                .durable(RETRY_QUEUE)
                .withArgument(
                        "x-message-ttl",
                        60000
                )
                .withArgument(
                        "x-dead-letter-exchange",
                        EXCHANGE_NAME
                )
                .withArgument(
                        "x-dead-letter-routing-key",
                        "push"
                )
                .build();
    }

    @Bean
    public Queue deadQueue(){

        return QueueBuilder
                .durable(DEAD_QUEUE)
                .build();
    }
}