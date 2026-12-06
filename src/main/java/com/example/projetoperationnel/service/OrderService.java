package com.example.projetoperationnel.service;

import com.example.projetoperationnel.dto.CreateOrderDTO;
import com.example.projetoperationnel.dto.CreateOrderItemDTO;
import com.example.projetoperationnel.entity.Client;
import com.example.projetoperationnel.entity.Order;
import com.example.projetoperationnel.entity.OrderDetails;
import com.example.projetoperationnel.entity.Product;
import com.example.projetoperationnel.repository.ClientRepository;
import com.example.projetoperationnel.repository.OrderRepository;
import com.example.projetoperationnel.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ClientRepository clientRepository;
    private final ProductRepository productRepository;

    @Transactional
    public Order createOrder(CreateOrderDTO dto) {
        Client client = clientRepository.findById(dto.clientId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Client with id " + dto.clientId() + " not found"));

        Order order = new Order();
        order.setClient(client);
        order.setDate(LocalDate.now());

        for (CreateOrderItemDTO item : dto.items()) {
            Product product = productRepository.findById(item.productId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Product with id " + item.productId() + " not found"));

            OrderDetails detail = new OrderDetails();
            detail.setOrder(order);
            detail.setProduct(product);
            detail.setPrix(product.getPrice());
            detail.setQuantite(item.quantity());
            order.getDetails().add(detail);
        }

        // grâce au cascade, les lignes sont enregistrées avec la commande
        return orderRepository.save(order);
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Order with id " + id + " not found"));
    }
}
