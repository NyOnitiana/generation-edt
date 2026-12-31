package mg.generation_edt.service;

// exception levee quand on ne peut pas couper une seance
public class DecalageHoraireException extends Exception {

    public DecalageHoraireException(String message) {
        super(message);
    }
}
