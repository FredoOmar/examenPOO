package reseauSociaux;

import java.time.LocalDate;


public abstract class Administrateur extends GroupeUtilisateur{


    public Administrateur(String identifiant, String nomUtilisateur, String email, LocalDate date, TypeUtilisateur type) {
        super(identifiant, nomUtilisateur, email, date, type);
    }

    @Override
    void CreerPublication(){
      if(type != null){

      }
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


    public void suprrimerUtilisateur(){

    }





}
