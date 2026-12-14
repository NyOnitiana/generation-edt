package mg.generation_edt.dao.salle;

import mg.generation_edt.model.Salle;
import mg.generation_edt.util.TestDBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import org.junit.Test;

import static org.junit.Assert.*;

public class SalleDAOImplTest {

    @Test
    public void testInsertSalle() throws Exception {

        SalleDAOImpl salleDAO = new SalleDAOImpl(TestDBConnection::getConnection);

        String nomUnique = "Salle_Test_" + System.currentTimeMillis();

        Salle salle = new Salle(null, nomUnique, 35, true);

        Long id = null;

        try {
            // Ajouter la salle
            id = salleDAO.insert(salle);

            // Vérifier que l'identifiant a été généré
            assertNotNull("L'identifiant ne doit pas être null", id);

            // Vérifier que la salle existe dans la base
            assertTrue(
                "La salle doit être retrouvée dans la base",
                salleDAO.findById(id).isPresent()
            );

        } finally {
            // Supprimer uniquement la salle créée par ce test
            if (id != null) {
                salleDAO.delete(id);
            }
        }
    }
    @Test
    public void testUpdateSalle() throws Exception {

        SalleDAOImpl salleDAO = new SalleDAOImpl(TestDBConnection::getConnection);

        String nomUnique = "Salle_Update_" + System.currentTimeMillis();

        Salle salle = new Salle(null, nomUnique, 30, true);

        Long id = null;

        try {
            // Créer une salle
            id = salleDAO.insert(salle);

            // Modifier ses informations
            salle.setIdSalle(id.intValue());
            salle.setNom(nomUnique + "_Modifiee");
            salle.setCapacite(50);
            salle.setStatut("INDISPONIBLE");

            // Enregistrer les modifications
            assertTrue(
                "La modification doit réussir",
                salleDAO.update(salle)
            );

            // Vérifier les nouvelles informations
            Salle salleModifiee = salleDAO.findById(id).orElse(null);

            assertNotNull(salleModifiee);
            assertEquals(nomUnique + "_Modifiee", salleModifiee.getNom());
            assertEquals(50, salleModifiee.getCapacite());
            assertEquals("INDISPONIBLE", salleModifiee.getStatut());

        } finally {
            // Nettoyer la base de données
            if (id != null) {
                salleDAO.delete(id);
            }
        }
    }

    @Test
    public void testDeleteSalle() throws Exception {

        SalleDAOImpl salleDAO = new SalleDAOImpl(TestDBConnection::getConnection);

        String nomUnique = "Salle_Delete_" + System.currentTimeMillis();

        Salle salle = new Salle(null, nomUnique, 25, true);

        // Créer une salle
        Long id = salleDAO.insert(salle);

        // Vérifier qu'elle existe
        assertTrue(salleDAO.findById(id).isPresent());

        // Supprimer la salle
        assertTrue(
            "La suppression doit réussir",
            salleDAO.delete(id)
        );

        // Vérifier qu'elle n'existe plus
        assertFalse(
            "La salle ne doit plus exister",
            salleDAO.findById(id).isPresent()
        );
    }

    @Test
    public void testFindAllSalles() throws Exception {

        SalleDAOImpl salleDAO = new SalleDAOImpl(TestDBConnection::getConnection);

        String nomUnique = "Salle_FindAll_" + System.currentTimeMillis();

        Salle salle = new Salle(null, nomUnique, 40, true);

        Long id = null;

        try {
            // Ajouter une salle temporaire
            id = salleDAO.insert(salle);

            // Récupérer toutes les salles
            java.util.List<Salle> salles = salleDAO.findAll();

            // Vérifier que la liste n'est pas vide
            assertNotNull(salles);
            assertFalse(salles.isEmpty());

            // Vérifier que notre salle est présente
                        boolean trouvee = false;

            for (Salle s : salles) {
                if (s.getId().equals(id)) {
                    trouvee = true;
                    break;
                }
            }

            assertTrue("La liste doit contenir la salle créée", trouvee);

        } finally {
            // Supprimer uniquement la salle du test
            if (id != null) {
                salleDAO.delete(id);
            }
        }
    }

        @Test
    public void testFindByIdSalle() throws Exception {

        SalleDAOImpl salleDAO = new SalleDAOImpl(TestDBConnection::getConnection);

        String nomUnique = "Salle_FindById_" + System.currentTimeMillis();

        Salle salle = new Salle(null, nomUnique, 45, true);

        Long id = null;

        try {
            // Ajouter une salle temporaire
            id = salleDAO.insert(salle);

            // Rechercher la salle par son identifiant
            Salle salleTrouvee = salleDAO.findById(id).orElse(null);

            // Vérifier les informations récupérées
            assertNotNull("La salle doit être retrouvée", salleTrouvee);
            assertEquals(nomUnique, salleTrouvee.getNom());
            assertEquals(45, salleTrouvee.getCapacite());
            assertEquals("DISPONIBLE", salleTrouvee.getStatut());

        } finally {
            // Supprimer uniquement la salle créée par le test
            if (id != null) {
                salleDAO.delete(id);
            }
        }
    }

        @Test
    public void testFindAllDisponibles() throws Exception {

        SalleDAOImpl salleDAO = new SalleDAOImpl(TestDBConnection::getConnection);

        String nomDisponible = "Salle_Dispo_" + System.currentTimeMillis();
        String nomIndisponible = "Salle_Indispo_" + System.currentTimeMillis();

        Salle salle1 = new Salle(null, nomDisponible, 30, true);
        Salle salle2 = new Salle(null, nomIndisponible, 40, false);

        Long id1 = null;
        Long id2 = null;

        try {
            // Créer deux salles avec des statuts différents
            id1 = salleDAO.insert(salle1);
            id2 = salleDAO.insert(salle2);

            // Récupérer uniquement les salles disponibles
            java.util.List<Salle> salles = salleDAO.findAllDisponibles();

            boolean disponibleTrouvee = false;
            boolean indisponibleTrouvee = false;

            for (Salle salle : salles) {
                if (salle.getNom().equals(nomDisponible)) {
                    disponibleTrouvee = true;
                }

                if (salle.getNom().equals(nomIndisponible)) {
                    indisponibleTrouvee = true;
                }
            }

            assertTrue("La salle disponible doit être présente", disponibleTrouvee);
            assertFalse("La salle indisponible ne doit pas être présente", indisponibleTrouvee);

        } finally {
            // Nettoyer les deux salles de test
            if (id1 != null) salleDAO.delete(id1);
            if (id2 != null) salleDAO.delete(id2);
        }
    }

        private Long insertAndGetId(Connection connection, String sql, Object... values)
              throws Exception {

        try (PreparedStatement statement = connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            for (int i = 0; i < values.length; i++) {
                statement.setObject(i + 1, values[i]);
            }

            statement.executeUpdate();

            try (ResultSet resultSet = statement.getGeneratedKeys()) {
                if (resultSet.next()) {
                    return resultSet.getLong(1);
                }
                throw new Exception("Impossible de récupérer l'identifiant");
            }
        }
    }
}

