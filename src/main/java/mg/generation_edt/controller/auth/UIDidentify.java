package mg.generation_edt.controller.auth;

import java.sql.SQLException;
import java.util.Optional;

import mg.generation_edt.dao.etudiant.EtudiantDAOImpl;
import mg.generation_edt.dao.ProfDAOImpl;
import mg.generation_edt.dao.admin.AdminDAOImpl;
import mg.generation_edt.model.Etudiant;
import mg.generation_edt.model.IProfesseur;
import mg.generation_edt.model.admin.IAdmin;


public class UIDidentify {
    
    private static EtudiantDAOImpl findingetu = new EtudiantDAOImpl();
    private static ProfDAOImpl findingprof = new ProfDAOImpl();

    public static  boolean existeEtudiant(String uid) throws SQLException
    {
        Optional<Etudiant> uidetu;

        uidetu = findingetu.findDetailsById(uid);

        return uidetu.isPresent();
    }

    public static  Optional<IProfesseur> existeProf(String uid) throws SQLException
    {
        Optional<IProfesseur> uidprof;

        uidprof = findingprof.findById(uid);

        return uidprof;
    }

    public static  Optional<IAdmin> existeAdmin(String uid) throws SQLException
    {
        return new AdminDAOImpl().findById(uid);
    }
}
