package fr.univartois.butinfo.r304.pacman.model.animated.GhostState;

import fr.univartois.butinfo.r304.pacman.model.animated.Fantomes;

/*
 * implements GhostStateInterface for invulnerable behavior : normal move
 */
public class InvulnerableState implements GhostStateInterface{
	Fantomes ghost;

	@Override
	public void move(Fantomes ghost, long delta) {
		ghost.onStep(delta);
	}
}
