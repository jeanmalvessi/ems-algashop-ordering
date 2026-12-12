package com.algaworks.algashop.ordering.core.ports.output.order;

import com.algaworks.algashop.ordering.core.application.OutboundIntegrationEvent;

public interface ForPublishingOrderIntegrationEvents {
    void send(OutboundIntegrationEvent event);
}
