
package mg.generation_edt.model;

import java.time.LocalTime;

public class Creneau {
    private Long id;
    private JourSemaine jour;
    private LocalTime heureDebut;
    private LocalTime heureFin;

    public Creneau(Long id,
                    JourSemaine jour,
                   LocalTime heureDebut,
                   LocalTime heureFin) {

        if (heureDebut == null || heureFin == null
                || jour == null || !heureDebut.isBefore(heureFin)) {
            throw new IllegalArgumentException("Créneau invalide");
        }

        this.id = id;
        this.jour = jour;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
    }

    public Long getId(){
        return id;
    }

    public JourSemaine getJour() {
        return jour;
    }

    public LocalTime getHeureDebut() {
        return heureDebut;
    }

    public LocalTime getHeureFin() {
        return heureFin;
    }

    public boolean chevauche(Creneau autre) {
        if (this.jour != autre.jour) {
            return false;
        }

        return heureDebut.isBefore(autre.heureFin)
                && autre.heureDebut.isBefore(heureFin);
    }
}
