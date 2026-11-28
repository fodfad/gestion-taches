package tn.iset.gestion_taches;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

// Tests unitaires du contrôleur (exécutés par "mvn test" / "mvn clean package")
class TacheControllerTest {

    @Test
    void ajouterUneTacheLuiDonneUnId() {
        TacheController controller = new TacheController();
        ResponseEntity<Tache> reponse = controller.ajouter(new Tache(null, "Réviser DevOps", false));

        assertEquals(HttpStatus.CREATED, reponse.getStatusCode());
        assertEquals(1L, reponse.getBody().getId());
        assertEquals(1, controller.lister().size());
    }

    @Test
    void ajouterAvecTitreVideRetourneBadRequest() {
        TacheController controller = new TacheController();
        ResponseEntity<Tache> reponse = controller.ajouter(new Tache(null, "  ", false));

        assertEquals(HttpStatus.BAD_REQUEST, reponse.getStatusCode());
        assertTrue(controller.lister().isEmpty());
    }

    @Test
    void modifierUneTache() {
        TacheController controller = new TacheController();
        controller.ajouter(new Tache(null, "Tâche 1", false));

        ResponseEntity<Tache> reponse = controller.modifier(1L, new Tache(null, "Tâche 1 modifiée", true));

        assertEquals(HttpStatus.OK, reponse.getStatusCode());
        assertEquals("Tâche 1 modifiée", reponse.getBody().getTitre());
        assertTrue(reponse.getBody().isTerminee());
    }

    @Test
    void supprimerUneTache() {
        TacheController controller = new TacheController();
        controller.ajouter(new Tache(null, "À supprimer", false));

        ResponseEntity<Void> reponse = controller.supprimer(1L);

        assertEquals(HttpStatus.NO_CONTENT, reponse.getStatusCode());
        assertTrue(controller.lister().isEmpty());
    }

    @Test
    void tacheInexistanteRetourne404() {
        TacheController controller = new TacheController();

        assertEquals(HttpStatus.NOT_FOUND, controller.obtenir(99L).getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, controller.supprimer(99L).getStatusCode());
    }
}
