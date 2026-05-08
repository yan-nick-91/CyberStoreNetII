package com.yann.cyberstorenet.transactions.domain.model;

import com.yann.cyberstorenet.transactions.domain.model.enums.MaterialType;
import com.yann.cyberstorenet.transactions.domain.model.vo.MaterialID;
import com.yann.cyberstorenet.transactions.domain.model.vo.MaterialName;
import com.yann.cyberstorenet.transactions.domain.model.vo.MaterialPrice;

public class Material {
    private final MaterialID ID;
    private final MaterialName name;
    private final MaterialType type;
    private final MaterialPrice price;

    private Material(MaterialID ID, MaterialName name, MaterialType type, MaterialPrice price) {
        this.ID = ID;
        this.name = name;
        this.type = type;
        this.price = price;
    }

    public static Material create(MaterialName name, MaterialType type, MaterialPrice price) {
        return new Material(MaterialID.generate(), name, type, price);
    }

    public static Material of(MaterialID ID, MaterialName name, MaterialType type, MaterialPrice price) {
        return new Material(ID, name, type, price);
    }

    public MaterialID getID() {
        return ID;
    }

    public MaterialName getName() {
        return name;
    }

    public MaterialType getType() {
        return type;
    }

    public MaterialPrice getPrice() {
        return price;
    }
}
