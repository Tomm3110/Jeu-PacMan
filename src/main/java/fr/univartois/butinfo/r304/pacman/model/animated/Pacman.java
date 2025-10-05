package fr.univartois.butinfo.r304.pacman.model.animated;

import javafx.beans.property.IntegerProperty;

public class Pacman extends AbstractAnimated{
    protected IntegerProperty pointDeVie;
    protected IntegerProperty score;

    public Pacman(PacmanGame game, int x, int y, Sprite sprite, IntegerProperty pointDeVie, IntegerProperty score) {
        super(game, x, y, sprite);
        this.pointDeVie = pointDeVie;
        this.score = score;
    }

    public IntegerProperty getPointDeVie(){
        return this.pointDeVie;
    }

    public IntegerProperty getScore(){
        return this.score;
    }

    // Collision avec une Pac-Gomme
    public void onCollisionWithPacGum(IAnimated other){
        // On regarde que l'objet est bien une Pac-Gomme & qu'il n'a pas déjà été consommé
        if(other instanceof PacGum pacGum && !pacGum.isDestroyed()){
            this.score += 1;
            pacGum.setDestroyed(true);
            game.pacGumEaten(pacGum);
        }
    }

    // Collision avec un Fantôme
    public void onCollisionWithGhost(IAnimated other) {
        // On regarde que l'objet est bien un Fantome
        if(other instanceof Fantomes){
            this.pointDeVie -= 1;
            if(getPointDeVie()==0){
                game.playerIsDead();
            }
        }
    }
}