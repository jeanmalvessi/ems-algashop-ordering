package com.algaworks.algashop.ordering.infrastructure.config.kafka;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Component
@Validated
@Data
@ConfigurationProperties("algashop.messaging.kafka")
public class AlgaShopMessagingKafkaProperties {
    @NotBlank
    private String productEventTopicName;

    @NotBlank
    private String orderEventTopicName;

    @Deprecated
    private String orderCommandTopicName;

    @Deprecated
    private String invoiceEventTopicName;

    @Deprecated
    private String stockEventTopicName;

    @NotBlank
    private String productEventsConsumerGroup;

    @Deprecated
    private String orderCommandsConsumerGroup;

    @Deprecated
    private String invoiceEventsConsumerGroup;

    @Deprecated
    private String stockEventsConsumerGroup;
    
    @NotBlank
    private String billingInvoiceCommandsTopicName;

    @NotBlank
    private String sagaRepliesTopicName;

    @NotBlank
    private String sagaRepliesConsumerGroup;

    @NotBlank
    private String productCatalogStockCommandsTopicName;

    @NotBlank
    private String notificationsEmailCommandsTopicName;
}
