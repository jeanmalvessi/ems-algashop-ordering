package com.algaworks.algashop.ordering.core.application.checkout;

import com.algaworks.algashop.ordering.core.application.checkout.command.ProcessAcceptedCheckoutIntegrationCommand;
import com.algaworks.algashop.ordering.core.application.order.event.OrderPlacedIntegrationEventAssembler;
import com.algaworks.algashop.ordering.core.application.order.snapshot.OrderSnapshotAssembler;
import com.algaworks.algashop.ordering.core.domain.model.order.Order;
import com.algaworks.algashop.ordering.core.domain.model.order.OrderId;
import com.algaworks.algashop.ordering.core.domain.model.order.Orders;
import com.algaworks.algashop.ordering.core.domain.model.shoppingcart.ShoppingCartId;
import com.algaworks.algashop.ordering.core.domain.model.shoppingcart.ShoppingCarts;
import com.algaworks.algashop.ordering.core.ports.input.checkout.ForProcessingCheckoutAccepted;
import com.algaworks.algashop.ordering.core.ports.output.order.ForPublishingOrderIntegrationEvents;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
@Deprecated
public class ProcessAcceptedCheckoutApplicationService implements ForProcessingCheckoutAccepted {

    private final Orders orders;
    private final ShoppingCarts shoppingCarts;
    private final OrderSnapshotAssembler orderSnapshotAssembler;
    private final OrderPlacedIntegrationEventAssembler orderPlacedIntegrationEventAssembler;
    private final ForPublishingOrderIntegrationEvents forPublishingOrderIntegrationEvents;

    @Override
    @Transactional
    public void process(ProcessAcceptedCheckoutIntegrationCommand event) {
        OrderId orderId = new OrderId(event.getAggregateId());

        if (orders.exists(orderId)) {
            log.info("Checkout command ignored order {} already exists", orderId);
            return;
        }

        Order order = orderSnapshotAssembler.toDomain(event.getOrder());
        orders.add(order);

        UUID rawShoppingCartId = null; //event.getOrder().shoppingCartId();
        if(rawShoppingCartId != null) {
            shoppingCarts.ofId(new ShoppingCartId(rawShoppingCartId)).ifPresent(shoppingCart -> {
                shoppingCart.empty();
                shoppingCarts.add(shoppingCart);
            });
        }

        forPublishingOrderIntegrationEvents.send(
            orderPlacedIntegrationEventAssembler.toIntegrationEvent(order)
        );
    }
}
