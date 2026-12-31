package mg.generation_edt.service;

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

    // verifie les horaires, les salles et les profs
    private final VerificationGenerationEdt verification = new VerificationGenerationEdt();

    // la version simple appelle la version avec decalage desactive
    public EmploiDuTemps generer(
            Classe classe,
            String anneeScolaire,
            Semestre semestre,
            List<AffectationEnseignement> affectations,
            List<Creneau> creneaux,
            List<Salle> salles) {

        return generer(
                classe,
                anneeScolaire,
                semestre,
                affectations,
                creneaux,
                salles,
                false);
    }

    // on passe les seances deja programmees par les autres classes
    public EmploiDuTemps generer(
            Classe classe,
            String anneeScolaire,
            Semestre semestre,
            List<AffectationEnseignement> affectations,
            List<Creneau> creneaux,
            List<Salle> salles,
            List<Seance> programmees) {

        return generer(
                classe,
                anneeScolaire,
                semestre,
                affectations,
                creneaux,
                salles,
                false,
                programmees);
    }

    // le booleen dit si on utilise le decalage
    public EmploiDuTemps generer(
            Classe classe,
            String anneeScolaire,
            Semestre semestre,
            List<AffectationEnseignement> affectations,
            List<Creneau> creneaux,
            List<Salle> salles,
            boolean avecDecalage) {

        return generer(
                classe,
                anneeScolaire,
                semestre,
                affectations,
                creneaux,
                salles,
                avecDecalage,
                new ArrayList<Seance>());
    }

    // generation avec decalage et salles deja prises
    public EmploiDuTemps generer(
            Classe classe,
            String anneeScolaire,
            Semestre semestre,
            List<AffectationEnseignement> affectations,
            List<Creneau> creneaux,
            List<Salle> salles,
            boolean avecDecalage,
            List<Seance> programmees) {

        if (classe == null || semestre == null || semestre.getIdSemestre() == null
                || affectations == null || creneaux == null || salles == null) {
            throw new IllegalArgumentException(
                    "Les données de génération sont obligatoires");
        }

        if (creneaux.isEmpty() || salles.isEmpty()) {
            throw new IllegalArgumentException(
                    "Il faut au moins un créneau et une salle");
        }

        if (programmees == null) {
            programmees = new ArrayList<Seance>();
        }

        List<Seance> seances = generateurSeances.generer(affectations, classe);

        EmploiDuTemps emploi = new EmploiDuTemps();
        emploi.setIdClasse(classe.getIdClasse());
        emploi.setIdSemestre(Math.toIntExact(semestre.getIdSemestre()));
        emploi.setNomSemestre(semestre.getNom().name().toLowerCase());
        emploi.setAnneeScolaire(anneeScolaire);

        String cleSemestre = emploi.getNomSemestre();

        for (int i = 0; i < seances.size(); i++) {
            Seance seance = seances.get(i);

            // sans decalage on prend le premier creneau qui convient
            if (!avecDecalage) {
                Creneau creneau = verification.choisirCreneau(seance, creneaux, i);
                verification.placerSeance(seance, creneau, classe, creneaux, salles, programmees, i, emploi, cleSemestre);
                continue;
            }

            // avec decalage on regarde les seances deja programmees
            Creneau creneau = verification.choisirCreneau(
                    seance, creneaux, emploi.getSeances(), i);

            if (creneau != null) {
                verification.placerSeance(seance, creneau, classe, creneaux, salles, programmees, i, emploi, cleSemestre);
                continue;
            }

            // si aucun creneau libre on coupe la seance en deux
            List<Seance> parties;
            try {
                parties = separerSeance(seance);
            } catch (DecalageHoraireException e) {
                throw new IllegalStateException(e.getMessage());
            }

            // on place chaque moitie dans un creneau libre
            for (int d = 0; d < parties.size(); d++) {
                Seance partie = parties.get(d);
                Creneau libre = verification.choisirCreneau(
                        partie, creneaux, emploi.getSeances(), i + d);
                if (libre == null) {
                    throw new IllegalStateException(
                            "Aucun créneau libre même après division");
                }
                verification.placerSeance(partie, libre, classe, creneaux, salles, programmees, i + d, emploi, cleSemestre);
            }
        }

        return emploi;
    }

    // code modifier
    // elle appelle la version avec avecDecalage = true
    public EmploiDuTemps genererAvecDecalage(
            Classe classe,
            String anneeScolaire,
            Semestre semestre,
            List<AffectationEnseignement> affectations,
            List<Creneau> creneaux,
            List<Salle> salles) {

        return generer(
                classe,
                anneeScolaire,
                semestre,
                affectations,
                creneaux,
                salles,
                true);
    }

    // on coupe la seance en deux parties de duree egale
    private List<Seance> separerSeance(Seance seance) throws DecalageHoraireException {
        // une seance trop petite ne peut pas etre coupee
        if (seance == null || seance.getDureeMinutes() <= 1) {
            throw new DecalageHoraireException("Impossible de diviser la seance");
        }

        int duree = seance.getDureeMinutes();
        int duree1 = duree / 2;
        int duree2 = duree - duree1;

        List<Seance> resultat = new ArrayList<Seance>();
        resultat.add(new Seance(
                seance.getMatiereObjet(),
                seance.getProfesseurObjet(),
                seance.getClasseObjet(),
                duree1));
        resultat.add(new Seance(
                seance.getMatiereObjet(),
                seance.getProfesseurObjet(),
                seance.getClasseObjet(),
                duree2));

        return resultat;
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

        // on garde toutes les seances deja placees pour les autres classes
        List<Seance> programmees = new ArrayList<Seance>();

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
                    salles,
                    programmees));
        }

        return resultats;
    }
}
