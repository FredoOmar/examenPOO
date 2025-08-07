package reseauSociaux;

import java.time.LocalDate;

public abstract class Moderateur extends GroupeUtilisateur{
    private String type ;

    public Moderateur(String identifiant, String nomUtilisateur, String email, LocalDate date, TypeUtilisateur type) {
        super(identifiant, nomUtilisateur, email, date, type);
    }


    @Override
    void CreerPublication(){

    }

    @Override
    void CommenterPublication() {

    }
    @Override
    void SupprimerPublication(){

    }
    @Override
    void SupprimerCommentaire(){

    }

}
