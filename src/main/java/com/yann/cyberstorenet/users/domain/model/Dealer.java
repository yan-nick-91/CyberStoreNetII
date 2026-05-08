package com.yann.cyberstorenet.users.domain.model;

import com.yann.cyberstorenet.users.domain.exceptions.InvalidRoleException;
import com.yann.cyberstorenet.users.domain.model.enums.Role;
import com.yann.cyberstorenet.users.domain.model.vo.Alias;
import com.yann.cyberstorenet.users.domain.model.vo.UserID;

import java.util.ArrayList;
import java.util.List;

public class Dealer {
    private final UserID ID;
    private final Alias alias;
    private final Role role;
    private List<Material> listOfMaterials = new ArrayList<>();
    private List<Client> listOfClients = new ArrayList<>();

    private Dealer(UserID ID, Alias alias) {
        this.ID = ID;
        this.alias = alias;
        this.role = Role.DEALER;
    }

    public static Dealer registerDealer(Alias alias) {
        return new Dealer(UserID.generate(), alias);
    }

    public static Dealer of(UserID id, Alias alias) {
        return new Dealer(id, alias);
    }

    public void addClient(Client client) {
        if (!role.equals(Role.DEALER)) throw new InvalidRoleException("User is not a dealer");
        listOfClients.add(client);
    }

    public void removeClient(Client client) {
        if (!role.equals(Role.DEALER)) throw new InvalidRoleException("User is not a dealer");
        listOfClients.remove(client);
    }

    public void addMaterial(Material material) {
        if (!role.equals(Role.DEALER)) throw new InvalidRoleException("User is not a dealer");
        listOfMaterials.add(material);
    }

    public void remove(Material material) {
        if (!role.equals(Role.DEALER)) throw new InvalidRoleException("User is not a dealer");
        listOfMaterials.remove(material);
    }

    public UserID getID() {
        return ID;
    }

    public Alias getAlias() {
        return alias;
    }

    public Role getRole() {
        return role;
    }

    public List<Client> getClients() {
        return listOfClients;
    }

    public void setClients(List<Client> clients) {
        this.listOfClients = clients;
    }

    public List<Material> getMaterials() {
        return listOfMaterials;
    }

    public void setMaterials(List<Material> materials) {
        this.listOfMaterials = materials;
    }
}
