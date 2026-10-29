package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "escrow_deal")
public class EscrowDeal {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private LocalDate dealDate;
    @Enumerated(EnumType.STRING)
    private DealStatus status;
    private String sellerName;
    private double amount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buyer_id")
    private Buyer buyer ;

    @ManyToOne(fetch = FetchType.LAZY )
    @JoinColumn(name = "escrow_agent_id")
    private EscrowAgent escrowAgent;


    public EscrowDeal(UUID id, LocalDate dealDate, DealStatus status, String sellerName, double amount, Buyer buyer, EscrowAgent escrowAgent) {
        this.id = id;
        this.dealDate = dealDate;
        this.status = status;
        this.sellerName = sellerName;
        this.amount = amount;
        this.buyer = buyer;
        this.escrowAgent = escrowAgent;
    }
    public EscrowDeal() {

    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDate getDealDate() {
        return dealDate;
    }

    public void setDealDate(LocalDate dealDate) {
        this.dealDate = dealDate;
    }

    public DealStatus getStatus() {
        return status;
    }

    public void setStatus(DealStatus status) {
        this.status = status;
    }

    public String getSellerName() {
        return sellerName;
    }

    public void setSellerName(String sellerName) {
        this.sellerName = sellerName;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Buyer getBuyer() {
        return buyer;
    }

    public void setBuyer(Buyer buyer) {
        this.buyer = buyer;
    }

    public EscrowAgent getEscrowAgent() {
        return escrowAgent;
    }

    public void setEscrowAgent(EscrowAgent escrowAgent) {
        this.escrowAgent = escrowAgent;
    }

}
