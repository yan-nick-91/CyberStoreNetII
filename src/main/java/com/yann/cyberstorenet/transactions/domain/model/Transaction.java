package com.yann.cyberstorenet.transactions.domain.model;

import com.yann.cyberstorenet.transactions.domain.model.vo.Price;
import com.yann.cyberstorenet.transactions.domain.model.vo.TransactionID;
import com.yann.cyberstorenet.transactions.domain.model.vo.TransactionLine;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class Transaction {
    private final TransactionID ID;
    private final Client client;
    private final Dealer dealer;
    private final List<TransactionLine> lines;
    private final Price totalPrice;

    private Transaction(TransactionID ID, Client client, Dealer dealer, List<TransactionLine> lines) {
        this.ID = ID;
        this.client = client;
        this.dealer = dealer;
        this.lines = lines;
        this.totalPrice = calculateTotalPrice();
    }

    public static Transaction of(TransactionID ID, Client client, Dealer dealer, List<TransactionLine> lines) {
        return new Transaction(ID, client, dealer, lines);
    }

    private Price calculateTotalPrice() {
        BigDecimal total = lines.stream()
                                .map(line -> line.getSubTotal().getValue())
                                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return Price.create(total);
    }

    public TransactionID getID() {
        return ID;
    }

    public Client getClient() {
        return client;
    }

    public Dealer getDealer() {
        return dealer;
    }

    public List<TransactionLine> getLines() {
        return lines;
    }

    public Price getTotalPrice() {
        return totalPrice;
    }
}
