package fr.univartois.butinfo.r304.pacman.model.animated.GhostState;

import fr.univartois.butinfo.r304.pacman.model.animated.Fantomes;

/*
 * implements GhostStateInterface for fleeing behavior, when pacman bite the ghost : flee faster than vulnerableState
 */
public class FleeingState implements GhostStateInterface{
	Fantomes ghost;

	@Override
	public void move(Fantomes ghost, long delta) {
		ghost.onStep(delta);
	}
}
