package mg.generation_edt.dao.matiere;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import mg.generation_edt.model.ClasseMatiere;
import mg.generation_edt.util.DBConnection;

public class ClasseMatiereDAOImpl implements IClasseMatiereDAO
{
    @Override
    public void insert(ClasseMatiere classeMatiere) throws SQLException
    {
        String sql = "INSERT INTO CLASSE_MATIERE "
                + "(id_classe, id_matiere, duree_seance_minutes, "
                + "heure_par_semaine, nb_seances_max_semaines) "
                + "VALUES (?, ?, ?, ?, ?)";

        try(Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setLong(1, classeMatiere.getIdClasse());
            statement.setLong(2, classeMatiere.getIdMatiere());
            statement.setInt(3, classeMatiere.getDureeSeanceMinutes());
            statement.setBigDecimal(4, classeMatiere.getHeureParSemaine);
            statement.
        }
    }
}