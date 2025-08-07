package reseauSociaux;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public abstract class GroupeUtilisateur {
        private String identifiant;
        private String nomUtilisateur;
        private String email;
        private LocalDate date;
        reseauSociaux.Administrateur.TypeUtilisateur type;


    public enum TypeUtilisateur { Utilisateur,Moderateur, Administrateur};

    public GroupeUtilisateur(String identifiant, String nomUtilisateur, String email, LocalDate date, Administrateur.TypeUtilisateur type) {
        this.identifiant = identifiant;
        this.nomUtilisateur = nomUtilisateur;
        this.email = email;
        this.date = date;
        this.type = type;
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }

    public Administrateur.TypeUtilisateur getType() {
        return type;
    }

    public void setType(Administrateur.TypeUtilisateur type) {
        this.type = type;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public void setNomUtilisateur(String nomUtilisateur) {
        this.nomUtilisateur = nomUtilisateur;
    }


    abstract void CreerPublication();

    abstract void CommenterPublication();

    abstract void SupprimerPublication();

    abstract void SupprimerCommentaire();

    public List<Utilisateur> chercherParNom(String nomUtilisateur) {
                 getNomUtilisateur().toUpperCase();
                  return nomUtilisateur.trim()
                    .contains(u -> u.getNomUtilisateur().equalsIgnoreCase(nomUtilisateur))
                    .collect(Collectors.toList());
        }

    }
}
