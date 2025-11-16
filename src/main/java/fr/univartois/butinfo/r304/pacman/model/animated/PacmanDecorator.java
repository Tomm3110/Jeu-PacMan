package fr.univartois.butinfo.r304.pacman.model.animated;


import fr.univartois.butinfo.r304.pacman.model.IAnimated;


public class PacmanDecorator extends Pacman {


    protected final Pacman decoratorPacman;
    private PacmanStateInterface currentState;
    private double invulnerabilityTime = 0;


    public PacmanDecorator(Pacman pacman) {
        super(pacman.game, pacman.getX(), pacman.getY(),
                pacman.getSprite(), pacman.getPointDeVie(), pacman.getScore());
        this.decoratorPacman = pacman;
        this.currentState = new InvulnerableState(this);
    }


    public void setState(PacmanStateInterface state) {
        this.currentState = state;
    }


    public PacmanStateInterface getState() {
        return currentState;
    }


    @Override
    public void onCollisionWithGhost(IAnimated other) {
        currentState.onDamage();
    }


    @Override
    public boolean onStep(long delta) {
        currentState.update(delta);
        return super.onStep(delta);
    }
}


