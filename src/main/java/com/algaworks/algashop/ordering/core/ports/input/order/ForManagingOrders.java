package com.algaworks.algashop.ordering.core.ports.input.order;

@Deprecated
public interface ForManagingOrders {
    void cancel(String rawOrderId);
    void markAsPaid(String rawOrderId);
    void markAsReady(String rawOrderId);
}
