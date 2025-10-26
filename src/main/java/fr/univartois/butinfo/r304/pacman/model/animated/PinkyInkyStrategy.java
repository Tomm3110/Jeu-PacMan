package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;

public class PinkyInkyStrategy implements FantomeStrategy {
    
    private static final double SPEED = PacmanGame.DEFAULT_SPEED * 0.75;
    private static final int ANTICIPATION_DISTANCE = 100;

    @Override
    public void move(Fantomes fantome, long delta) {
        Pacman player = (Pacman) fantome.game.getPlayer();
        
        // Position actuelle de Pac-Man
        int playerX = player.getX();
        int playerY = player.getY();
        
        // Anticiper où va Pac-Man en fonction de sa vitesse
        int targetX = playerX;
        int targetY = playerY;
        
        if (player.getHorizontalSpeed() > 0) {
            targetX += ANTICIPATION_DISTANCE; // Pac-Man va à droite
        } else if (player.getHorizontalSpeed() < 0) {
            targetX -= ANTICIPATION_DISTANCE; // Pac-Man va à gauche
        }
        
        if (player.getVerticalSpeed() > 0) {
            targetY += ANTICIPATION_DISTANCE; // Pac-Man va en bas
        } else if (player.getVerticalSpeed() < 0) {
            targetY -= ANTICIPATION_DISTANCE; // Pac-Man va en haut
        }
        
        // Se déplacer vers la position anticipée
        int ghostX = fantome.getX();
        int ghostY = fantome.getY();
        int dx = targetX - ghostX;
        int dy = targetY - ghostY;
        
        if (Math.abs(dx) > Math.abs(dy)) {
            fantome.setHorizontalSpeed(dx > 0 ? SPEED : -SPEED);
            fantome.setVerticalSpeed(0);
        } else {
            fantome.setVerticalSpeed(dy > 0 ? SPEED : -SPEED);
            fantome.setHorizontalSpeed(0);
        }
    }
}