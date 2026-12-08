package com.example.course.entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Builder
@Entity
@Table(name = "tb_order")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Order implements Serializable {
    @Id//ta falando pro JPA qual desses campos são as chave primária no banco de dados
    @GeneratedValue(strategy = GenerationType.IDENTITY)//isso serve para falar para o banco de dados que, pela chave primária ser um tipo numérico, da par ser incrementado/somado
    private Long id;
    private Instant moment;
    @ManyToOne
    @JoinColumn(name = "client")//incrementa no código a associação um para muitos, ja que um usuário por fazer muitos pdidos
    private User client;//coleção NUNCA coloca o set, ja que os pedidos só serão atualizados pelos prórprios clientes!
}
