package exercice_mr_ly.exercice_spring.controller;

import exercice_mr_ly.exercice_spring.entities.Client;
import exercice_mr_ly.exercice_spring.entities.Compte;
import exercice_mr_ly.exercice_spring.service.BanqueService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class BanqueController {
    private final BanqueService banqueService;

    public BanqueController(BanqueService banqueService) {
        this.banqueService = banqueService;
    }

    // 1️⃣ GET /api/clients  — ADMIN
    @GetMapping("/clients")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Client> getClients() {
        return banqueService.getAllClients();
    }

    // 2️⃣ GET /api/solde/{idCompte} — USER ou ADMIN
    @GetMapping("/solde/{idCompte}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public BigDecimal getSolde(@PathVariable Long idCompte) {
        return banqueService.getSolde(idCompte);
    }

    // 3️⃣ POST /api/comptes — ADMIN
    @PostMapping("/comptes")
    @PreAuthorize("hasRole('ADMIN')")
    public Compte createCompte(@RequestBody Map<String, Object> request) {
        Long clientId = Long.valueOf(request.get("clientId").toString());
        BigDecimal soldeInitial = new BigDecimal(request.get("soldeInitial").toString());
        return banqueService.createCompte(clientId, soldeInitial);
    }

    // 4️⃣ POST /api/transfert — USER
    @PostMapping("/transfert")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<String> transfert(@RequestBody Map<String, Object> request) {
        Long idSource = Long.valueOf(request.get("idSource").toString());
        Long idDestination = Long.valueOf(request.get("idDestination").toString());
        BigDecimal montant = new BigDecimal(request.get("montant").toString());
        banqueService.transfert(idSource, idDestination, montant);
        return ResponseEntity.ok("Transfert effectué avec succès");
    }
}
