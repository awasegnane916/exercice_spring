package exercice_mr_ly.exercice_spring.service;

import exercice_mr_ly.exercice_spring.entities.Client;
import exercice_mr_ly.exercice_spring.entities.Compte;
import exercice_mr_ly.exercice_spring.repositories.ClientRepository;
import exercice_mr_ly.exercice_spring.repositories.CompteRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BanqueService {
    private final ClientRepository clientRepository;
    private final CompteRepository compteRepository;

    public BanqueService(ClientRepository clientRepository, CompteRepository compteRepository) {
        this.clientRepository = clientRepository;
        this.compteRepository = compteRepository;
    }

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public BigDecimal getSolde(Long idCompte) {
        return compteRepository.findById(idCompte)
                .orElseThrow(() -> new RuntimeException("Compte introuvable"))
                .getSolde();
    }

    public Compte createCompte(Long idClient, BigDecimal soldeInitial) {
        Client client = clientRepository.findById(idClient)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));
        Compte compte = new Compte(client, soldeInitial);
        return compteRepository.save(compte);
    }

    @Transactional
    public void transfert(Long idSource, Long idDestination, BigDecimal montant) {
        Compte source = compteRepository.findById(idSource)
                .orElseThrow(() -> new RuntimeException("Compte source introuvable"));
        Compte destination = compteRepository.findById(idDestination)
                .orElseThrow(() -> new RuntimeException("Compte destination introuvable"));

        if (source.getSolde().compareTo(montant) < 0)
            throw new RuntimeException("Solde insuffisant");

        source.setSolde(source.getSolde().subtract(montant));
        destination.setSolde(destination.getSolde().add(montant));
    }
}