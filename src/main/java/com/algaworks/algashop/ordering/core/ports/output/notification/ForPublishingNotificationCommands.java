package com.algaworks.algashop.ordering.core.ports.output.notification;

import com.algaworks.algashop.ordering.core.application.OutboundIntegrationCommand;

public interface ForPublishingNotificationCommands {
    void send(OutboundIntegrationCommand command);
}
