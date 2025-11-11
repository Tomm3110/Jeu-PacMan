package fr.univartois.butinfo.r304.pacman.model.animated.ghost;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.*;

public class Fantomes extends AbstractAnimated {
    private FantomeStrategy strategy;
    
    private Couleur couleur;

    public enum Couleur {
        ROUGE, BLEU, ORANGE, ROSE
    }

    public Fantomes(PacmanGame game, double xPosition, double yPosition, 
                    Sprite sprite, Couleur couleur, FantomeStrategy strategy) {
        super(game, xPosition, yPosition, sprite);
        this.couleur = couleur;
        this.strategy = strategy;
    }

    public static String getSpriteIdentifier(Couleur couleur) {
        return switch (couleur) {
            case ROUGE -> "ghosts/red/1";
            case BLEU -> "ghosts/blue/1";
            case ORANGE -> "ghosts/orange/1";
            case ROSE -> "ghosts/pink/1";
        };
    }

    @Override
    public void onSpawn() {
    }

    @Override
    public boolean onStep(long delta) {
        if (strategy != null) {
            strategy.move(this, delta);
        }
        return super.onStep(delta);
    }
    public Couleur getCouleur() {
        return couleur;
    }

    public void setCouleur(Couleur couleur) {
        this.couleur = couleur;
    }

    public void setStrategy(FantomeStrategy strategy) {
        this.strategy = strategy;
    }
}