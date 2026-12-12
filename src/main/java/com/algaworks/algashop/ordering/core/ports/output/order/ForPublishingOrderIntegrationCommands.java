package com.algaworks.algashop.ordering.core.ports.output.order;

import com.algaworks.algashop.ordering.core.application.OutboundIntegrationCommand;

@Deprecated
public interface ForPublishingOrderIntegrationCommands {
    void send(OutboundIntegrationCommand command);
}
