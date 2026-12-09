
package mg.generation_edt.service;

import static org.junit.Assert.*;

import java.sql.SQLException;
import java.util.List;

import org.junit.Test;

import mg.generation_edt.model.Seance;

public class ChargementSeancesServiceTest {

    @Test
    public void testerChargementSeances() throws SQLException {

        ChargementSeancesService service = new ChargementSeancesService();

        List<Seance> seances = service.chargerSeances();

        assertNotNull(seances);

        System.out.println("Nombre de séances : " + seances.size());

        for (Seance seance : seances) {
            System.out.println("ID : " + seance.getId());
            System.out.println("Matière : " + seance.getMatiere().getNom());
            System.out.println("Professeur : " + seance.getProfesseur().getNomComplet());
            System.out.println("Groupe : " + seance.getGroupe().getNom());
            System.out.println("Durée : " + seance.getDureeMinutes() + " minutes");
            System.out.println("-------------------------");
        }
    }
}
