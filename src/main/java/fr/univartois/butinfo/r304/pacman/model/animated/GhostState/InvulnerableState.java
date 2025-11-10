package fr.univartois.butinfo.r304.pacman.model.animated.GhostState;

import fr.univartois.butinfo.r304.pacman.model.animated.Fantomes;

public class InvulnerableState implements GhostStateInterface{
	Fantomes ghost;

	public InvulnerableState(Fantomes ghost) {
		this.ghost = ghost;
	}

	public void move(long delta) {
		ghost.onStep(delta);
	}
}
