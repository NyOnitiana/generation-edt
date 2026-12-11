package mg.generation_edt.dao.salle;

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.List;
import java.util.Optional;

import mg.generation_edt.model.Salle;

public class SalleDAOImplTest {

    private final ISalleDAO salleDAO = new SalleDAOImpl();

    @Test
    public void testInsert() throws Exception {

        Salle salle = new Salle(null, "Salle_Test_Insert", 30, true);

        Long id = salleDAO.insert(salle);

        assertNotNull("L'identifiant ne doit pas être null", id);

        salleDAO.delete(id);
    }

    @Test
    public void testFindById() throws Exception {

        Salle salle = new Salle(null, "Salle_Test_Find", 25, true);

        Long id = salleDAO.insert(salle);

        Optional<Salle> resultat = salleDAO.findById(id);

        assertTrue("La salle doit être retrouvée", resultat.isPresent());
        assertEquals("Salle_Test_Find", resultat.get().getNom());

        salleDAO.delete(id);
    }

    @Test
    public void testFindAll() throws Exception {

        Salle salle = new Salle(null, "Salle_Test_All", 40, true);

        Long id = salleDAO.insert(salle);

        List<Salle> salles = salleDAO.findAll();

        assertNotNull(salles);

        boolean salleTrouvee = salles.stream()
           .anyMatch(s -> s.getId().equals(id));

        assertTrue("La salle ajoutée doit être présente dans la liste", salleTrouvee);

        salleDAO.delete(id);
    }

    @Test
    public void testUpdate() throws Exception {

        Salle salle = new Salle(null, "Salle_Test_Update", 30, true);

        Long id = salleDAO.insert(salle);

        salle.setIdSalle(id.intValue());
        salle.setCapacite(50);
        salle.setStatut("INDISPONIBLE");

        boolean resultat = salleDAO.update(salle);

        assertTrue("La modification doit réussir", resultat);

        Optional<Salle> salleModifiee = salleDAO.findById(id);

        assertTrue(salleModifiee.isPresent());
        assertEquals(50, salleModifiee.get().getCapacite());
        assertEquals("INDISPONIBLE", salleModifiee.get().getStatut());

        salleDAO.delete(id);
    }

    @Test
    public void testDelete() throws Exception {

        Salle salle = new Salle(null, "Salle_Test_Delete", 20, true);

        Long id = salleDAO.insert(salle);

        boolean resultat = salleDAO.delete(id);

        assertTrue("La suppression doit réussir", resultat);

        Optional<Salle> salleSupprimee = salleDAO.findById(id);

        assertFalse("La salle ne doit plus exister", salleSupprimee.isPresent());
    }