package fr.univartois.butinfo.r304.pacman.model.animated;


import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.animation.PauseTransition;
import javafx.util.Duration;


public class InvulnerableState implements PacmanStateInterface {


    private static final long DUREE = 1000;
    public long remainingTime;


    private final PacmanDecorator pacman;


    public InvulnerableState(PacmanDecorator pacman) {
        this.pacman = pacman;
        this.remainingTime = DUREE;
    }


    @Override
    public void onDamage() {
        // par defaut cette methode ne fait rien
    }


    @Override
    public void update(long delta) {
        remainingTime -= delta;


        if (remainingTime <= 0) {
            pacman.setState(new VulnerableState(pacman));
        }
    }
}


