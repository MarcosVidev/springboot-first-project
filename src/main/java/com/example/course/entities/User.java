package com.example.course.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Builder
@Entity
@Table(name = "tb_user")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class User implements Serializable {
    @Id//ta falando pro JPA qual desses campos são as chave primária no banco de dados
    @GeneratedValue(strategy = GenerationType.IDENTITY)//isso serve para falar para o banco de dados que, pela chave primária ser um tipo numérico, da par ser incrementado/somado
    @EqualsAndHashCode.Include
    private Long id;

    private String name;
    private String email;
    private String password;
    private String phone;
    @JsonIgnore//serve para parar uma instacição infinita, ja que um fica puxando o outro e acaba caindo em um loop eterno
    @OneToMany(mappedBy = "client") //incrementa no código a associação um para muitos, ja que um usuário por fazer muitos pdidos
    @ToString.Exclude
    private List<Order> orders = new ArrayList<>();//coleção NUNCA coloca o set, ja que os pedidos só serão atualizados pelos prórprios clientes!
}
