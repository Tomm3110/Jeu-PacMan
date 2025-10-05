package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.property.ObjectProperty;
import javafx.scene.SpotLight;
import javafx.scene.image.Image;
import java.util.Random;

public class Fantomes extends AbstractAnimated {

    private long timeSinceLastChange = 0;
    private static final long DIRECTION_CHANGE_DELAY = 2000;

    private Couleur couleur;
    Random rand = new Random();


    public enum Couleur {
        ROUGE, BLEU, ORANGE, ROSE
    }

    public Fantomes(PacmanGame game, double xPosition,
                    double yPosition, Sprite sprite, Couleur couleur) {
        super(game, xPosition, yPosition, sprite);
        this.couleur=couleur;
    }

    @Override
    public void onSpawn() {
        String path = switch (couleur) {
            case ROUGE -> "/fr/univartois/butinfo/r304/pacman/sprites/ghosts/red/1.png";
            case BLEU -> "/fr/univartois/butinfo/r304/pacman/sprites/ghosts/blue/1.png";
            case ORANGE -> "/fr/univartois/butinfo/r304/pacman/sprites/ghosts/orange/1.png";
            case ROSE -> "/fr/univartois/butinfo/r304/pacman/sprites/ghosts/pink/1.png";
        };

    }

    @Override
    public boolean onStep(long delta) {
        timeSinceLastChange += delta;
        switch (couleur) {
            case ROUGE:
                if (timeSinceLastChange >= DIRECTION_CHANGE_DELAY) {
                    if (rand.nextBoolean()) {
                        setHorizontalSpeed(rand.nextInt(201) - 100);
                        setVerticalSpeed(0);
                    } else {
                        setVerticalSpeed(rand.nextInt(201) - 100);
                        setHorizontalSpeed(0);
                    }
                    timeSinceLastChange = 0;
                }
                break;
            case BLEU:
                if (timeSinceLastChange >= DIRECTION_CHANGE_DELAY) {
                    if (rand.nextBoolean()) {
                        setHorizontalSpeed(rand.nextInt(201) - 100);
                        setVerticalSpeed(0);
                    } else {
                        setVerticalSpeed(rand.nextInt(201) - 100);
                        setHorizontalSpeed(0);
                    }
                    timeSinceLastChange = 0;
                }
                break;
            case ORANGE:
                if (timeSinceLastChange >= DIRECTION_CHANGE_DELAY) {
                    if (rand.nextBoolean()) {
                        setHorizontalSpeed(rand.nextInt(201) - 100);
                        setVerticalSpeed(0);
                    } else {
                        setVerticalSpeed(rand.nextInt(201) - 100);
                        setHorizontalSpeed(0);
                    }
                    timeSinceLastChange = 0;
                }
                break;
            case ROSE:
                if (timeSinceLastChange >= DIRECTION_CHANGE_DELAY) {
                    if (rand.nextBoolean()) {
                        setHorizontalSpeed(rand.nextInt(201) - 100);
                        setVerticalSpeed(0);
                    } else {
                        setVerticalSpeed(rand.nextInt(201) - 100);
                        setHorizontalSpeed(0);
                    }
                    timeSinceLastChange = 0;
                }
        }
        return super.onStep(delta);
    }


    public Couleur getCouleur() {
        return couleur;
    }

    public void setCouleur(Couleur couleur) {
        this.couleur = couleur;
    }


    //void setVerticalSpeed(double speed);
    //void setHorizontalSpeed(double speed);
//    Sprite getSprite();
    //ObjectProperty<Image> imageProperty();
//void onSpawn();
//    void onDespawn();



}

