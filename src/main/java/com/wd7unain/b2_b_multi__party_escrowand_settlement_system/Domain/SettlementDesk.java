package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain;

import jakarta.persistence.*;


import java.util.UUID;
@Entity
@Table(name = "settlement_desk")
public class SettlementDesk {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private int deskNumber;
    private String name ;



    public SettlementDesk(UUID id, int deskNumber, String name) {
        this.id = id;
        this.deskNumber = deskNumber;
        this.name = name;
    }

    public SettlementDesk() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public int getDeskNumber() {
        return deskNumber;
    }

    public void setDeskNumber(int deskNumber) {
        this.deskNumber = deskNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}
