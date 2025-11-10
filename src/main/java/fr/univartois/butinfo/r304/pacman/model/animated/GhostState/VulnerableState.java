package fr.univartois.butinfo.r304.pacman.model.animated.GhostState;

import fr.univartois.butinfo.r304.pacman.model.animated.Fantomes;

/*
 * implements GhostStateInterface for vulnerable behavior, when pacman eat a megagum
 */
public class VulnerableState implements GhostStateInterface{
	Fantomes ghost;

	@Override
	public void move(Fantomes ghost, long delta) {
		ghost.onStep(delta);
	}
}
