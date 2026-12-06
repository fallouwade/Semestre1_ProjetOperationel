package com.example.projetoperationnel.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "client_id")
    @JsonIgnoreProperties("orders") 
    private Client client;


    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderDetails> details = new ArrayList<>();
}
