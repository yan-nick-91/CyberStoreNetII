package com.yann.cyberstorenet.transactions.domain.model;

import com.yann.cyberstorenet.transactions.domain.model.enums.ReliabilityTier;
import com.yann.cyberstorenet.transactions.domain.model.vo.Alias;
import com.yann.cyberstorenet.transactions.domain.model.vo.UserID;

import java.util.ArrayList;
import java.util.List;

public class Dealer {
    private final UserID ID;
    private final Alias alias;

    private Dealer(UserID ID, Alias alias) {
        this.ID = ID;
        this.alias = alias;
    }

    public static Dealer create(Alias alias) {
        return new Dealer(UserID.generate(), alias);
    }

    public static Dealer of(UserID ID, Alias alias) {
        return new Dealer(ID, alias);
    }

    public UserID getID() {
        return ID;
    }

    public Alias getAlias() {
        return alias;
    }
}
