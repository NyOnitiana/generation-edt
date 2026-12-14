package mg.generation_edt.controller.admin;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import mg.generation_edt.model.AffectationEnseignement;
import mg.generation_edt.dao.IProfDAO;
import mg.generation_edt.dao.ProfDAOImpl;
import mg.generation_edt.dao.matiere.IMatiereDAO;
import mg.generation_edt.dao.matiere.MatiereDAOImpl;
import mg.generation_edt.dao.salle.ISalleDAO;
import mg.generation_edt.dao.salle.SalleDAOImpl;
import mg.generation_edt.exception.MatiereException;
import mg.generation_edt.model.IProfesseur;
import mg.generation_edt.model.Salle;
import mg.generation_edt.model.matiere.IMatiere;
import mg.generation_edt.dao.classe.IClasseDAO;
import mg.generation_edt.dao.classe.ClasseDAOImpl;
import mg.generation_edt.dao.creneau.ICreneauDAO;
import mg.generation_edt.dao.creneau.CreneauDAOImpl;
import mg.generation_edt.dao.professeur.IProfMatiereDAO;
import mg.generation_edt.dao.professeur.ProfMatiereDAOImpl;
import mg.generation_edt.dao.semestre.ISemestreDAO;
import mg.generation_edt.dao.semestre.SemestreDAOImpl;
import mg.generation_edt.model.Semestre;
import mg.generation_edt.dao.affectation.IAffectationEnseignementDAO;
import mg.generation_edt.dao.affectation.AffectationEnseignementDAOImpl;
import mg.generation_edt.service.GenerationEdtService;
import mg.generation_edt.model.EmploiDuTemps;
import mg.generation_edt.model.Classe;
import mg.generation_edt.model.Creneau;

@WebServlet("/admin/generation-edt")
public class GenerationEdtServlet extends HttpServlet {

        private final IProfDAO professeurDAO = new ProfDAOImpl();
        private final IMatiereDAO matiereDAO = new MatiereDAOImpl();
        private final ISalleDAO salleDAO = new SalleDAOImpl();
        private final IClasseDAO classeDAO = new ClasseDAOImpl();
        private final ICreneauDAO creneauDAO = new CreneauDAOImpl();
        private final IProfMatiereDAO profMatiereDAO = new ProfMatiereDAOImpl();
        private final ISemestreDAO semestreDAO = new SemestreDAOImpl();
        private final IAffectationEnseignementDAO affectationDAO = new AffectationEnseignementDAOImpl();
        private final GenerationEdtService generationService = new GenerationEdtService();

        @Override
        protected void doGet(
                        HttpServletRequest request,
                        HttpServletResponse response)
                        throws ServletException, IOException {

                chargerDonnees(request, response, false);
        }

        @Override
        protected void doPost(
                        HttpServletRequest request,
                        HttpServletResponse response)
                        throws ServletException, IOException {

                chargerDonnees(request, response, true);
        }

        private void chargerDonnees(
                        HttpServletRequest request,
                        HttpServletResponse response,
                        boolean demandeGeneration)
                        throws ServletException, IOException {

                try {
                        List<IProfesseur> professeurs = professeurDAO.findAll();
                        List<IMatiere> matieres = matiereDAO.afficher();
                        List<Salle> salles = salleDAO.findAll();
                        List<Classe> classes = classeDAO.findAll();
                        List<Creneau> creneaux = creneauDAO.findAll();
                        List<Semestre> semestres = semestreDAO.findAll();
                        List<Map<String, Object>> associationsProfMatiere = profMatiereDAO.listerAssociations();
                        Map<Integer, List<AffectationEnseignement>> affectationsParClasse = new HashMap<>();

                        for (Classe classe : classes) {
                                affectationsParClasse.put(
                                                classe.getIdClasse(),
                                                affectationDAO.findByClasse(classe.getIdClasse()));
                        }

                        request.setAttribute("nombreProfesseurs", professeurs.size());
                        request.setAttribute("nombreMatieres", matieres.size());
                        request.setAttribute("nombreSalles", salles.size());
                        request.setAttribute("nombreClasses", classes.size());
                        request.setAttribute("nombreCreneaux", creneaux.size());
                        request.setAttribute(
                                        "nombreAssociationsProfMatiere",
                                        associationsProfMatiere.size());
                        request.setAttribute("nombreSemestres", semestres.size());
                        request.setAttribute("semestres", semestres);

                        if (demandeGeneration) {
                                String anneeScolaire = request.getParameter("anneeScolaire");
                                Long idSemestre = Long.valueOf(request.getParameter("idSemestre"));

                                Semestre semestreChoisi = null;
                                for (Semestre semestre : semestres) {
                                        if (idSemestre.equals(semestre.getIdSemestre())) {
                                                semestreChoisi = semestre;
                                                break;
                                        }
                                }

                                if (semestreChoisi == null) {
                                        throw new IllegalArgumentException("Semestre introuvable");
                                }

                                List<EmploiDuTemps> emploisDuTemps = generationService.genererPourClasses(
                                                classes,
                                                affectationsParClasse,
                                                anneeScolaire,
                                                semestreChoisi,
                                                creneaux,
                                                salles);

                                request.setAttribute("emploisDuTemps", emploisDuTemps);
                                request.setAttribute("message", "Génération terminée.");
                        } else {
                                request.setAttribute("message", "Données disponibles chargées depuis la BDD.");
                        }

                } catch (SQLException | MatiereException e) {
                        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                        request.setAttribute(
                                        "message",
                                        "Impossible de charger les données depuis la BDD.");
                } catch (IllegalArgumentException | IllegalStateException e) {
                        request.setAttribute("message", "Génération impossible : " + e.getMessage());
                }

                request.getRequestDispatcher(
                                "/WEB-INF/views/admin/generation_edt.jsp")
                                .forward(request, response);
        }
}