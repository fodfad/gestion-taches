package tn.iset.gestion_taches;

// Modèle : une tâche de la liste (id, titre, état)
public class Tache {

    private Long id;
    private String titre;
    private boolean terminee;

    public Tache() {
    }

    public Tache(Long id, String titre, boolean terminee) {
        this.id = id;
        this.titre = titre;
        this.terminee = terminee;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public boolean isTerminee() {
        return terminee;
    }

    public void setTerminee(boolean terminee) {
        this.terminee = terminee;
    }
}
