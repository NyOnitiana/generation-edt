package mg.generation_edt.service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import mg.generation_edt.model.AffectationEnseignement;
import mg.generation_edt.model.Classe;
import mg.generation_edt.model.Creneau;
import mg.generation_edt.model.EmploiDuTemps;
import mg.generation_edt.model.Salle;
import mg.generation_edt.model.Seance;
import mg.generation_edt.model.Semestre;

public class GenerationEdtService {

    private final GenerateurSeances generateurSeances = new GenerateurSeances();

    public EmploiDuTemps generer(
            Classe classe,
            String anneeScolaire,
            Semestre semestre,
            List<AffectationEnseignement> affectations,
            List<Creneau> creneaux,
            List<Salle> salles) {

        if (classe == null || semestre == null || semestre.getIdSemestre() == null
                || affectations == null || creneaux == null || salles == null) {
            throw new IllegalArgumentException(
                    "Les données de génération sont obligatoires");
        }

        if (creneaux.isEmpty() || salles.isEmpty()) {
            throw new IllegalArgumentException(
                    "Il faut au moins un créneau et une salle");
        }

        List<Seance> seances = generateurSeances.generer(affectations, classe);

        // EmploiDuTemps emploi = new EmploiDuTemps(null, classe, anneeScolaire,
        // semestre);
        EmploiDuTemps emploi = new EmploiDuTemps();
        emploi.setIdClasse(classe.getIdClasse());
        emploi.setIdSemestre(Math.toIntExact(semestre.getIdSemestre()));
        emploi.setNomSemestre(semestre.getNom().name().toLowerCase());
        emploi.setAnneeScolaire(anneeScolaire);

        for (int i = 0; i < seances.size(); i++) {
            Seance seance = seances.get(i);
            Creneau creneau = choisirCreneau(seance, creneaux, i);
            Salle salle = choisirSalle(classe, salles, i);

            seance.programmer(creneau, salle);
            emploi.getSeances().add(seance);
        }

        return emploi;
    }

    private Creneau choisirCreneau(
            Seance seance,
            List<Creneau> creneaux,
            int index) {

        for (int decalage = 0; decalage < creneaux.size(); decalage++) {
            int position = (index + decalage) % creneaux.size();
            Creneau creneau = creneaux.get(position);

            long dureeCreneau = Duration.between(
                    creneau.getHeureDebut(),
                    creneau.getHeureFin()).toMinutes();

            if (seance.getDureeMinutes() <= dureeCreneau) {
                return creneau;
            }
        }

        throw new IllegalStateException(
                "Aucun créneau assez long pour la séance");
    }

    private Salle choisirSalle(
            Classe classe,
            List<Salle> salles,
            int index) {

        for (int decalage = 0; decalage < salles.size(); decalage++) {
            int position = (index + decalage) % salles.size();
            Salle salle = salles.get(position);

            if (salle.isDisponible()
                    && salle.getCapacite() >= classe.getEffectif()) {
                return salle;
            }
        }

        throw new IllegalStateException(
                "Aucune salle disponible avec une capacité suffisante");
    }

    public List<EmploiDuTemps> genererPourClasses(
            List<Classe> classes,
            Map<Integer, List<AffectationEnseignement>> affectationsParClasse,
            String anneeScolaire,
            Semestre semestre,
            List<Creneau> creneaux,
            List<Salle> salles) {

        if (classes == null || affectationsParClasse == null) {
            throw new IllegalArgumentException(
                    "Les classes et leurs affectations sont obligatoires");
        }

        List<EmploiDuTemps> resultats = new ArrayList<>();

        for (Classe classe : classes) {
            if (classe == null || classe.getIdClasse() == null) {
                throw new IllegalArgumentException(
                        "Chaque classe doit avoir un identifiant");
            }

            List<AffectationEnseignement> affectations = affectationsParClasse.get(classe.getIdClasse());

            if (affectations == null || affectations.isEmpty()) {
                throw new IllegalArgumentException(
                        "Aucune affectation trouvée pour la classe "
                                + classe.getNom());
            }

            resultats.add(generer(
                    classe,
                    anneeScolaire,
                    semestre,
                    affectations,
                    creneaux,
                    salles));
        }

        return resultats;
    }
}