package reseauSociaux;

import java.time.LocalDate;

public abstract class Utilisateur extends GroupeUtilisateur{


    public Utilisateur(String identifiant, String nomUtilisateur, String email, LocalDate date, TypeUtilisateur type) {
        super(identifiant, nomUtilisateur, email, date, type);
    }

    @Override
    void CreerPublication(){

    }

    @Override
    void CommenterPublication() {

    }

}
