package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain;

import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;
@Entity
@Table(name = "escrow_agent")
public class EscrowAgent {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String firstName ;
    private String lastName;
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "settlement_desk_id" )
    private SettlementDesk settlementDesk ;

    @ManyToMany
    @JoinTable(name = "escrow_agent_currency")
    private List<Currency>currencies;

    public EscrowAgent() {
    }

    public EscrowAgent(UUID id, String firstName, String lastName, String email, SettlementDesk settlementDesk, List<Currency> currencies) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.settlementDesk = settlementDesk;
        this.currencies = currencies;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public SettlementDesk getSettlementDesk() {
        return settlementDesk;
    }

    public void setSettlementDesk(SettlementDesk settlementDesk) {
        this.settlementDesk = settlementDesk;
    }

    public List<Currency> getCurrencies() {
        return currencies;
    }

    public void setCurrencies(List<Currency> currencies) {
        this.currencies = currencies;
    }
}
