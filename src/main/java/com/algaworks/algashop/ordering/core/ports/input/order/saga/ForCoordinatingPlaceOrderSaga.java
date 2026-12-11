package com.algaworks.algashop.ordering.core.ports.input.order.saga;

public interface ForCoordinatingPlaceOrderSaga {
    void start(String rawOrderId);
}
