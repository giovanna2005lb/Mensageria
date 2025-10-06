package br.com.fiap.Mensageria.record;

import br.com.fiap.Mensageria.model.OrderItem;

import java.util.List;

public record OrderCreatedMessage(
        String orderId,
        String clientId,
        List<OrderItem> items
) {}
