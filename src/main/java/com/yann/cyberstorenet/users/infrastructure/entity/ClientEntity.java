package com.yann.cyberstorenet.users.infrastructure.entity;

import com.yann.cyberstorenet.users.domain.model.enums.Role;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity(name = "user.ClientEntity")
@Table(name = "clients")
public class ClientEntity {
    @Id
    private UUID ID;
    @Column(nullable = false)
    private String alias;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @ManyToMany(mappedBy = "listOfClients")
    private List<DealerEntity> relationToDealer = new ArrayList<>();

    public ClientEntity() {
    }

    public ClientEntity(UUID ID, String alias, Role role) {
        this.ID = ID;
        this.alias = alias;
        this.role = role;
    }

    public UUID getID() {
        return ID;
    }

    public String getAlias() {
        return alias;
    }

    public Role getRole() {
        return role;
    }

    public List<DealerEntity> getDealers() {
        return relationToDealer;
    }
}
