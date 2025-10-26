package fr.univartois.butinfo.r304.pacman.model.animated;

public interface FantomeStrategy {
    /**
     * Détermine et applique le déplacement du fantôme.
     * Modifie les vitesses horizontale et verticale du fantôme.
     *
     * @param fantome Le fantôme qui utilise cette stratégie
     * @param delta Temps écoulé depuis la dernière étape (en ms)
     */
    void move(Fantomes fantome, long delta);
}
