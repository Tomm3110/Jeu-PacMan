package fr.univartois.butinfo.r304.pacman.model.animated.pacman;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.gums.PacGum;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

import javafx.beans.property.IntegerProperty;

public class Pacman extends AbstractAnimated {
    protected IntegerProperty pointDeVie;
    protected IntegerProperty score;

    public Pacman(PacmanGame game, int x, int y, Sprite sprite, IntegerProperty pointDeVie, IntegerProperty score) {
        super(game, x, y, sprite);
        this.pointDeVie = pointDeVie;
        this.score = score;
    }

    public static String getSpriteIdentifier(int frame) {
        return switch (frame) {
            case 1 -> "pacman/closed";
            case 2 -> "pacman/half-open";
            case 3 -> "pacman/open";
            default -> "pacman/closed"; // Sécurité
        };    }

    public IntegerProperty getPointDeVie(){
        return this.pointDeVie;
    }

    public IntegerProperty getScore(){
        return this.score;
    }

    public IntegerProperty setScore(IntegerProperty score){
        return score;
    }

    // Collision avec une Pac-Gomme
    public void onCollisionWithPacGum(IAnimated other){
        // On regarde que l'objet est bien une Pac-Gomme & qu'il n'a pas déjà été consommé
        if(other instanceof PacGum pacGum && !pacGum.isDestroyed()){
            this.score.set(this.score.getValue() + 1);
            pacGum.setDestroyed(true);
            game.pacGumEaten(pacGum);
        }
    }

    // Collision avec un Fantôme
    public void takeDamage() {
        this.pointDeVie.set(this.pointDeVie.getValue() - 1);
        if (this.pointDeVie.get() == 0) {
            game.playerIsDead();
        }
    }
}