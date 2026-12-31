package mg.generation_edt.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import mg.generation_edt.model.Seance;
import mg.generation_edt.util.DBConnection;

public class EdtTmpDAOimpl implements IEdtTmpDAO
{
    @Override
    public void ajoute(List<Seance> seances) throws SQLException
    {
        //Prepare l'sql qui copie tout les informations du seance dans la la table EDT_TMP
        String sql = """
            INSERT INTO EDT_TMP (
                id_seance,
                id_edt,
                id_classe,
                id_matiere,
                id_prof,
                id_salle,
                id_creneau,
                statut_seance
            )
            SELECT
                se.id_seance,
                se.id_edt,
                se.id_classe,
                se.id_matiere,
                se.id_prof,
                se.id_salle,
                se.id_creneau,
                'prise'
            FROM SEANCE se
            WHERE se.id_seance = ?
            ON DUPLICATE KEY UPDATE
                id_edt = VALUES(id_edt),
                id_classe = VALUES(id_classe),
                id_matiere = VALUES(id_matiere),
                id_prof = VALUES(id_prof),
                id_salle = VALUES(id_salle),
                id_creneau = VALUES(id_creneau),
                statut_seance = 'prise'
            """;

        try (Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql))
        {
            for (Seance seance : seances)
            {
                if (seance == null || seance.getIdSeance() <= 0)
                {
                    throw new IllegalArgumentException("Une séance valide est requise.");
                }
                statement.setInt(1, seance.getIdSeance());
                if (statement.executeUpdate() == 0)
                {
                    throw new SQLException("La séance " + seance.getIdSeance()+ " est introuvable.");    
                }
            }
        }
        catch (SQLException | RuntimeException exception)
        {
            throw exception;
        }
    }

    //vide tout la table
    @Override
    public void vider() throws SQLException
    {
        String sql = "DELETE FROM EDT_TMP";

        try (Connection connexion = DBConnection.getConnection();
             PreparedStatement statement = connexion.prepareStatement(sql))
        {
            statement.executeUpdate();
        }
    }

    //change le statut du seance
    @Override
    public void changeStatut(Seance seance, String statut) throws SQLException
    {
        String sql = """
            UPDATE EDT_TMP
            SET statut_seance = ?
            WHERE id_seance = ?
            """;

        try (Connection connexion = DBConnection.getConnection();
             PreparedStatement statement = connexion.prepareStatement(sql))
        {
            statement.setString(1, statut);
            statement.setInt(2, seance.getIdSeance());
            statement.executeUpdate();
        }
    }
}
