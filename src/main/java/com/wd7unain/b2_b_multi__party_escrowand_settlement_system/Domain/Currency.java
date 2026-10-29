package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;
import java.util.UUID;
@Entity
@Table(name = "currency")
public class Currency {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name ;

    @JsonIgnore
    @ManyToMany(mappedBy = "currencies")
    private List<EscrowAgent> escrowAgents;

    public Currency(UUID id, String name, List<EscrowAgent> escrowAgents) {
        this.id = id;
        this.name = name;
        this.escrowAgents = escrowAgents;
    }

    public Currency() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<EscrowAgent> getEscrowAgents() {
        return escrowAgents;
    }

    public void setEscrowAgents(List<EscrowAgent> escrowAgents) {
        this.escrowAgents = escrowAgents;
    }
}
