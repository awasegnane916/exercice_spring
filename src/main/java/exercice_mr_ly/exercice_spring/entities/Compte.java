package exercice_mr_ly.exercice_spring.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal solde = BigDecimal.ZERO;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    public Compte() {}
    public Compte(Client client, BigDecimal solde) {
        this.client = client;
        this.solde = solde;
    }

    // getters/setters
    public Long getId() { return id; }
    public BigDecimal getSolde() { return solde; }
    public void setSolde(BigDecimal solde) { this.solde = solde; }
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
}
