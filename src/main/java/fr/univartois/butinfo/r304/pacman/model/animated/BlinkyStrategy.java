package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;

public class BlinkyStrategy implements FantomeStrategy {
    
    private static final double SPEED = PacmanGame.DEFAULT_SPEED * 0.8;

    @Override
    public void move(Fantomes fantome, long delta) {
        // Récupérer les positions
        int ghostX = fantome.getX();
        int ghostY = fantome.getY();
        int playerX = fantome.game.getPlayer().getX();
        int playerY = fantome.game.getPlayer().getY();
        
        // Calculer les différences
        int dx = playerX - ghostX;
        int dy = playerY - ghostY;
        
        // Se déplacer sur l'axe où la distance est la plus grande
        if (Math.abs(dx) > Math.abs(dy)) {
            // Se déplacer horizontalement vers Pac-Man
            fantome.setHorizontalSpeed(dx > 0 ? SPEED : -SPEED);
            fantome.setVerticalSpeed(0);
        } else {
            // Se déplacer verticalement vers Pac-Man
            fantome.setVerticalSpeed(dy > 0 ? SPEED : -SPEED);
            fantome.setHorizontalSpeed(0);
        }
    }
}