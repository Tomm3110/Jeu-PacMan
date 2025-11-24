package fr.univartois.butinfo.r304.pacman.model.animated.ghost.GhostState;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.Pacman;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;

/*
 * implements GhostStateInterface for invulnerable behavior : normal move
 */
public class InvulnerableState implements GhostStateInterface{
    @Override
    public void move(Fantomes ghost, long delta) {
        ghost.getStrategy().move(ghost, delta);
    }

    @Override
    public void collideWithPacman(Fantomes ghost, PacmanGame game, Pacman pacman) {
        pacman.takeDamage();
    }

    @Override
    public String getSpriteIdentifier(Fantomes ghost) {
        return Fantomes.getSpriteIdentifier(ghost.getCouleurOriginale());
    }
}
