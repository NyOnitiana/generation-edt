
package mg.generation_edt.model;

import java.util.ArrayList;
import java.util.List;

public class EmploiDuTempsNiveau {

    private String niveau;
    private List<EmploiDuTemps> emploisDuTemps;

    public EmploiDuTempsNiveau(String niveau) {
        this.niveau = niveau;
        this.emploisDuTemps = new ArrayList<>();
    }

    public void ajouterEmploiDuTemps(EmploiDuTemps emploiDuTemps) {
        if (emploiDuTemps != null) {
            emploisDuTemps.add(emploiDuTemps);
        }
    }

    public String getNiveau() {
        return niveau;
    }

    public List<EmploiDuTemps> getEmploisDuTemps() {
        return emploisDuTemps;
    }
}
