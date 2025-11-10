package fr.univartois.butinfo.r304.pacman.model.animated.GhostState;

import fr.univartois.butinfo.r304.pacman.model.animated.Fantomes;

public class GhostStateDecorator {
	private Fantomes ghost;
	private GhostStateInterface state;

	public GhostStateDecorator(Fantomes ghost, GhostStateInterface state) {
		this.ghost = ghost;
		this.state = state;
	}
}
