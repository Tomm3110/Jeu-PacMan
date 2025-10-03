package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.property.ObjectProperty;
import javafx.scene.image.Image;

public class Fantomes extends AbstractAnimated {

    private Couleur couleur;

    public Fantomes(PacmanGame game, double xPosition,
                    double yPosition, Sprite sprite, Couleur couleur) {
        super(game, xPosition, yPosition, sprite);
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

//    Sprite getSprite();
    //ObjectProperty<Image> imageProperty();
//void onSpawn();
//    void onDespawn();
}

