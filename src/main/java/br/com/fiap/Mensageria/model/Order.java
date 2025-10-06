package br.com.fiap.Mensageria.model;

import java.util.List;

public class Order {
    public String orderId;
    public String clienteId;
    List<OrderItem> items;
}
