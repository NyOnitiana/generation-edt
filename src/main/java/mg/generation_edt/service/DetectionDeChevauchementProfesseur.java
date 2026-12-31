package mg.generation_edt.service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import mg.generation_edt.model.Classe;
import mg.generation_edt.model.Creneau;
import mg.generation_edt.model.EmploiDuTemps;
import mg.generation_edt.model.IProfesseur;
import mg.generation_edt.model.Seance;

public class DetectionDeChevauchementProfesseur {

    public List<String> detecter(List<EmploiDuTemps> emplois) {
        List<SeanceInfo> seances = new ArrayList<SeanceInfo>();

        if (emplois == null) {
            return new ArrayList<String>();
        }

        // on recupere les seances de toutes les classes
        for (EmploiDuTemps emploi : emplois) {
            if (emploi == null) {
                continue;
            }
            String semestre = emploi.getNomSemestre();
            for (Seance seance : emploi.getSeances()) {
                seances.add(new SeanceInfo(semestre, seance));
            }
        }

        return detecterInfos(seances);
    }

    public List<String> detecter(EmploiDuTemps emploi) {
        List<EmploiDuTemps> emplois = new ArrayList<EmploiDuTemps>();
        emplois.add(emploi);
        return detecter(emplois);
    }

    public List<String> detecter(List<Seance> seances, String semestre) {
        List<SeanceInfo> infos = new ArrayList<SeanceInfo>();

        if (seances != null) {
            for (Seance seance : seances) {
                infos.add(new SeanceInfo(semestre, seance));
            }
        }

        return detecterInfos(infos);
    }

    private List<String> detecterInfos(List<SeanceInfo> infos) {
        Set<String> conflits = new LinkedHashSet<String>();

        // on verifie si un prof a 2 classes en meme temps
        for (int i = 0; i < infos.size(); i++) {
            SeanceInfo s1 = infos.get(i);

            for (int j = i + 1; j < infos.size(); j++) {
                SeanceInfo s2 = infos.get(j);

                if (!egal(s1.semestre, s2.semestre)) {
                    continue;
                }
                if (!egal(s1.professeur, s2.professeur)) {
                    continue;
                }
                if (egal(s1.classe, s2.classe)) {
                    continue;
                }
                if (s1.creneau == null || s2.creneau == null
                        || !s1.creneau.chevauche(s2.creneau)) {
                    continue;
                }

                String premiereClasse = premiereClasse(s1.classe, s2.classe);
                String deuxiemeClasse = premiereClasse.equals(s1.classe)
                        ? s2.classe
                        : s1.classe;

                conflits.add(s1.semestre + " : " + s1.professeur + " : "
                        + premiereClasse + ", " + deuxiemeClasse);
            }
        }

        return new ArrayList<String>(conflits);
    }

    // comparaison de deux textes sans erreur si un des deux est null
    private boolean egal(String a, String b) {
        if (a == null) {
            return b == null;
        }
        return a.equals(b);
    }

    private String premiereClasse(String c1, String c2) {
        return c1.compareTo(c2) <= 0 ? c1 : c2;
    }

    private static class SeanceInfo {
        private final String semestre;
        private final String professeur;
        private final String classe;
        private final Creneau creneau;

        private SeanceInfo(String semestre, Seance seance) {
            this.semestre = semestre;
            this.professeur = identifiantProf(seance.getProfesseurObjet());
            this.classe = identifiantClasse(seance);
            this.creneau = seance.getCreneauObjet();
        }

        private String identifiantProf(IProfesseur professeur) {
            if (professeur == null) {
                return "?";
            }
            if (professeur.getId() != null) {
                return professeur.getId();
            }
            return professeur.getNom() + " " + professeur.getPrenom();
        }

        private String identifiantClasse(Seance seance) {
            Classe classe = seance.getClasseObjet();
            if (classe != null && classe.getIdClasse() != null) {
                return String.valueOf(classe.getIdClasse());
            }
            return seance.getClasse();
        }
    }
}
