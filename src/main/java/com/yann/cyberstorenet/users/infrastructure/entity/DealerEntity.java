package com.yann.cyberstorenet.users.infrastructure.entity;

import com.yann.cyberstorenet.users.domain.model.enums.Role;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity(name = "user.DealerEntity")
@Table(name = "dealers")
public class DealerEntity {
    @Id
    private UUID ID;
    @Column(nullable = false)
    private String alias;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @ManyToMany
    @JoinTable(name = "dealer_client",
            joinColumns = @JoinColumn(name = "dealer_id"),
            inverseJoinColumns = @JoinColumn(name = "client_id"))
    private List<ClientEntity> listOfClients = new ArrayList<>();

    @ManyToMany
    @JoinTable(name = "dealer_material",
            joinColumns = @JoinColumn(name = "dealer_id"),
            inverseJoinColumns = @JoinColumn(name = "material_id"))
    private List<MaterialEntity> listOfMaterials = new ArrayList<>();

    public DealerEntity() {
    }

    public DealerEntity(UUID ID, String alias, Role role,
                        List<ClientEntity> clientEntityList,
                        List<MaterialEntity> materialEntityList) {
        this.ID = ID;
        this.alias = alias;
        this.role = role;
        setClients(clientEntityList);
        setMaterials(materialEntityList);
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

    public List<ClientEntity> getClients() {
        return listOfClients;
    }

    public void setClients(List<ClientEntity> clients) {
        this.listOfClients = clients != null ? new ArrayList<>(clients) : new ArrayList<>();
    }

    public List<MaterialEntity> getMaterials() {
        return listOfMaterials;
    }

    public void setMaterials(List<MaterialEntity> materials) {
        this.listOfMaterials = materials != null ? new ArrayList<>(materials) : new ArrayList<>();
    }
}
