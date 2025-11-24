package fr.univartois.butinfo.r304.pacman.model.animated.ghost.GhostState;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;

/*
 * implements GhostStateInterface for fleeing behavior, when pacman bite the ghost : flee faster than vulnerableState
 */
public class FleeingState implements GhostStateInterface{
    private long startTime;
    private static final long MAX_DURATION = 5000;
    private static final long BLINK_INTERVAL = 200; // Clignote toutes les 200ms
    private static final int SPEED_MULTIPLIER = 3; // Le fantôme va 3x plus vite

    public FleeingState() {
        this.startTime = System.currentTimeMillis();
    }

    @Override
    public void move(Fantomes ghost, long delta) {
        if (System.currentTimeMillis() - startTime > MAX_DURATION) {
            ghost.setState(new InvulnerableState());
            return;
        }

        ghost.getStrategy().move(ghost, delta * SPEED_MULTIPLIER);

        double distance = Math.sqrt(Math.pow(ghost.getX() - ghost.getOriginalX(), 2)
                + Math.pow(ghost.getY() - ghost.getOriginalY(), 2));

        if (distance < 10) {
            ghost.setX(ghost.getOriginalX());
            ghost.setY(ghost.getOriginalY());
            ghost.setState(new InvulnerableState());
        }
    }

    @Override
    public void collideWithPacman(Fantomes ghost, PacmanGame game, Pacman pacman) {
    }

    @Override
    public String getSpriteIdentifier(Fantomes ghost) {
        long elapsedTime = System.currentTimeMillis() - startTime;

        if ((elapsedTime / BLINK_INTERVAL) % 2 == 0) {
            return "ghosts/afraid/1";
        } else {
            return "ghosts/afraid/2";
        }
    }
}
