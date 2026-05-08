package com.yann.cyberstorenet.transactions.domain.model;

import com.yann.cyberstorenet.transactions.domain.model.vo.Alias;
import com.yann.cyberstorenet.transactions.domain.model.vo.UserID;

public class Client {
    private final UserID ID;
    private final Alias alias;

    private Client(UserID ID, Alias alias) {
        this.ID = ID;
        this.alias = alias;
    }

    public static Client create(Alias alias) {
        return new Client(UserID.generate(), alias);
    }

    public static Client of(UserID ID, Alias alias) {
        return new Client(ID, alias);
    }

    public UserID getID() {
        return ID;
    }

    public Alias getAlias() {
        return alias;
    }
}
