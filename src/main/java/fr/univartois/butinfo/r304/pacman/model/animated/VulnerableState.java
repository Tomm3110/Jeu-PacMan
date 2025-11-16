package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;


public class VulnerableState implements PacmanStateInterface {


    private final PacmanDecorator pacman;


    public VulnerableState(PacmanDecorator pacman) {
        this.pacman = pacman;
    }


    @Override
    public void onDamage() {
        pacman.getPointDeVie().set(pacman.getPointDeVie().get() - 1);


        if (pacman.getPointDeVie().get() <= 0) {
            pacman.game.playerIsDead();
            return;
        }


        pacman.setState(new InvulnerableState(pacman));
    }


    @Override
    public void update(long delta) {
    }
}
