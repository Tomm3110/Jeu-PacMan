package fr.univartois.butinfo.r304.pacman.model.animated.ghost.GhostState;

import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;

/*
 * Interface for Ghost's state
 */
public interface GhostStateInterface {
	public void move(Fantomes ghost, long delta);
}
