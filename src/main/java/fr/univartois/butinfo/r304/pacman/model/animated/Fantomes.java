package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;

public class Fantomes extends AbstractAnimated {

    private Couleur couleur;

    public Fantomes() {
        this.couleur=couleur;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        
    }

    public enum Couleur {
        ROUGE, BLEU, ORANGE, ROSE
    }

    public Couleur getCouleur() {
        return couleur;
    }

    public void setCouleur(Couleur couleur) {
        this.couleur = couleur;
    }


}

