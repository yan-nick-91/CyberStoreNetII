package com.yann.cyberstorenet.users.domain.model;

import com.yann.cyberstorenet.users.domain.model.enums.Role;
import com.yann.cyberstorenet.users.domain.model.vo.Alias;
import com.yann.cyberstorenet.users.domain.model.vo.UserID;

import java.util.ArrayList;
import java.util.List;

public class Client {
    private final UserID ID;
    private final Alias alias;
    private final Role role;
    private final List<Dealer> relationToDealer = new ArrayList<>();

    private Client(UserID ID, Alias alias) {
        this.ID = ID;
        this.alias = alias;
        this.role = Role.CLIENT;
    }

    public static Client registerClient(Alias alias) {
        return new Client(UserID.generate(), alias);
    }

    public static Client of(UserID id, Alias alias) {
        return new Client(id, alias);
    }

    public void addDealer(Dealer dealer) {
        relationToDealer.add(dealer);
    }

    public void removeDealer(Dealer dealer) {
        relationToDealer.remove(dealer);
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

    public List<Dealer> getDealers() {
        return relationToDealer;
    }
}
