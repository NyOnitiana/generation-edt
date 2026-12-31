package mg.generation_edt.service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import mg.generation_edt.model.Classe;
import mg.generation_edt.model.Creneau;
import mg.generation_edt.model.EmploiDuTemps;
import mg.generation_edt.model.Salle;
import mg.generation_edt.model.Seance;

public class DetectionDeChevauchementSalle {

    public boolean aConflit(Seance candidat, List<Seance> seances) {
        if (candidat == null) {
            return false;
        }
        return aConflit(candidat.getCreneauObjet(), candidat.getSalleObjet(), seances);
    }

    // on passe le creneau et la salle directement, sans fabriquer de seance
    public boolean aConflit(Creneau c1, Salle salle, List<Seance> seances) {
        if (c1 == null || salle == null || salle.getNom() == null || seances == null) {
            return false;
        }

        String nomSalle = salle.getNom();

        for (int i = 0; i < seances.size(); i++) {
            Seance s = seances.get(i);

            if (s.getCreneauObjet() == null || s.getSalleObjet() == null) {
                continue;
            }

            // meme salle et horaire qui se chevauche
            if (nomSalle.equals(s.getSalleObjet().getNom()) && c1.chevauche(s.getCreneauObjet())) {
                return true;
            }
        }

        return false;
    }

    public List<String> detecter(List<EmploiDuTemps> emplois)
    {
        List<SalleInfo> infos = new ArrayList<SalleInfo>();

        if (emplois == null)
        {
            return new ArrayList<String>();
        }

        // on prend toutes les seances
        for (int e = 0; e < emplois.size(); e++) {
            EmploiDuTemps emploi = emplois.get(e);

            if (emploi == null) {
                continue;
            }

            String semestre = emploi.getNomSemestre();
            List<Seance> seances = emploi.getSeances();

            for (int i = 0; i < seances.size(); i++) {
                Seance seance = seances.get(i);
                infos.add(new SalleInfo(semestre, seance));
            }
        }

        return detecterInfos(infos);
    }

    public List<String> detecter(EmploiDuTemps emploi)
    {
        List<EmploiDuTemps> emplois = new ArrayList<EmploiDuTemps>();
        emplois.add(emploi);
        return detecter(emplois);
    }

    public List<String> detecter(List<Seance> seances, String semestre)
    {
        List<SalleInfo> infos = new ArrayList<SalleInfo>();

        if (seances == null)
        {
            return new ArrayList<String>();
        }

        for (int i = 0; i < seances.size(); i++) {
            Seance seance = seances.get(i);
            infos.add(new SalleInfo(semestre, seance));
        }

        return detecterInfos(infos);
    }

    private List<String> detecterInfos(List<SalleInfo> infos)
    {
        List<String> conflits = new ArrayList<String>();

        // on regarde si une salle est utilisee par 2 classes en meme temps
        for (int i = 0; i < infos.size(); i++) {
            SalleInfo s1 = infos.get(i);

            if (s1.creneau == null || s1.salle == null) {
                continue;
            }

            Set<String> classes = new LinkedHashSet<String>();
            classes.add(s1.classe);

            for (int j = 0; j < infos.size(); j++) {
                if (i == j) {
                    continue;
                }

                SalleInfo s2 = infos.get(j);

                if (s2.creneau == null || s2.salle == null) {
                    continue;
                }

                if (egal(s1.semestre, s2.semestre)
                        && egal(s1.salle, s2.salle)
                        && s1.creneau.getJour() == s2.creneau.getJour()
                        && s1.creneau.chevauche(s2.creneau)) {
                    classes.add(s2.classe);
                }
            }

            if (classes.size() > 1) {
                String ligne = s1.semestre + " : " + s1.salle + " : "
                        + s1.creneau.getJour() + " : " + String.join(",", classes);

                if (conflits.contains(ligne) == false) {
                    conflits.add(ligne);
                }
            }
        }

        return conflits;
    }

    // comparaison de deux textes sans erreur si un des deux est null
    private boolean egal(String a, String b) {
        if (a == null) {
            return b == null;
        }
        return a.equals(b);
    }

    private static class SalleInfo
    {
        private final String semestre;
        private final String classe;
        private final String salle;
        private final Creneau creneau;

        private SalleInfo(String semestre, Seance seance)
        {
            this.semestre = semestre;
            this.classe = identifiantClasse(seance);
            this.salle = identifiantSalle(seance);
            this.creneau = seance.getCreneauObjet();
        }

        private String identifiantClasse(Seance seance) {
            Classe classe = seance.getClasseObjet();
            if (classe != null && classe.getIdClasse() != null) {
                return String.valueOf(classe.getIdClasse());
            }
            if (classe != null) {
                return classe.getNom() + " " + classe.getNiveau();
            }
            return seance.getClasse();
        }

        private String identifiantSalle(Seance seance) {
            Salle salle = seance.getSalleObjet();
            if (salle != null && salle.getNom() != null) {
                return salle.getNom();
            }
            return seance.getSalle();
        }
    }
}
