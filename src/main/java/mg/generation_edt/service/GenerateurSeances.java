package mg.generation_edt.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import mg.generation_edt.model.AffectationEnseignement;
import mg.generation_edt.model.Classe;
import mg.generation_edt.model.Seance;

public class GenerateurSeances {

    public Map<Integer, List<Seance>> genererParMatiere(
            List<AffectationEnseignement> affectations,
            Classe classe) {

        if (affectations == null || affectations.isEmpty()) {
            throw new IllegalArgumentException(
                    "Aucune affectation disponible");
        }
        if (classe == null) {
            throw new IllegalArgumentException(
                    "La classe est obligatoire");
        }

        Map<Integer, List<Seance>> seancesParMatiere = new LinkedHashMap<>();

        for (AffectationEnseignement affectation : affectations) {
            if (affectation == null || affectation.getMatiere() == null
                    || affectation.getProfesseur() == null) {
                throw new IllegalArgumentException(
                        "Une affectation est invalide");
            }

            int duree = affectation.getDureeSeanceMinutes();
            float heures = affectation.getHeureParSemaine();
            int maximum = affectation.getNombreSeancesMaxParSemaine();

            if (duree <= 0 || heures <= 0 || maximum <= 0) {
                throw new IllegalArgumentException(
                        "Durée, volume horaire et maximum de séances "
                                + "doivent être positifs");
            }

            int nombreSelonVolume = (int) (heures * 60 / duree);
            int nombreAGenerer = Math.min(nombreSelonVolume, maximum);

            if (nombreAGenerer <= 0) {
                throw new IllegalArgumentException(
                        "Le volume horaire ne permet aucune séance");
            }

            int matiereId = affectation.getMatiere().getId();
            List<Seance> seances = seancesParMatiere.computeIfAbsent(
                    matiereId,
                    cle -> new ArrayList<>());

            for (int i = 0; i < nombreAGenerer; i++) {
                seances.add(new Seance(
                        affectation.getMatiere(),
                        affectation.getProfesseur(),
                        classe,
                        duree));
            }
        }

        return seancesParMatiere;
    }

    public List<Seance> generer(
            List<AffectationEnseignement> affectations,
            Classe classe) {

        List<Seance> resultat = new ArrayList<>();

        for (List<Seance> seances : genererParMatiere(
                affectations, classe).values()) {
            resultat.addAll(seances);
        }

        return resultat;
    }
}
