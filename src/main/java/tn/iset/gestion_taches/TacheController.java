package tn.iset.gestion_taches;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// API REST de gestion des tâches (stockage en mémoire, sans base de données)
@RestController
@RequestMapping("/api/taches")
public class TacheController {

    private final Map<Long, Tache> taches = new ConcurrentHashMap<>();
    private final AtomicLong compteur = new AtomicLong(0);

    // GET /api/taches : liste de toutes les tâches
    @GetMapping
    public List<Tache> lister() {
        return new ArrayList<>(taches.values());
    }

    // GET /api/taches/{id} : une tâche
    @GetMapping("/{id}")
    public ResponseEntity<Tache> obtenir(@PathVariable Long id) {
        Tache t = taches.get(id);
        if (t == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(t);
    }

    // POST /api/taches : ajouter une tâche
    @PostMapping
    public ResponseEntity<Tache> ajouter(@RequestBody Tache tache) {
        if (tache.getTitre() == null || tache.getTitre().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        tache.setId(compteur.incrementAndGet());
        taches.put(tache.getId(), tache);
        return ResponseEntity.status(HttpStatus.CREATED).body(tache);
    }

    // PUT /api/taches/{id} : modifier une tâche
    @PutMapping("/{id}")
    public ResponseEntity<Tache> modifier(@PathVariable Long id, @RequestBody Tache nouvelle) {
        Tache existante = taches.get(id);
        if (existante == null) {
            return ResponseEntity.notFound().build();
        }
        existante.setTitre(nouvelle.getTitre());
        existante.setTerminee(nouvelle.isTerminee());
        return ResponseEntity.ok(existante);
    }

    // DELETE /api/taches/{id} : supprimer une tâche
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        if (taches.remove(id) == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
