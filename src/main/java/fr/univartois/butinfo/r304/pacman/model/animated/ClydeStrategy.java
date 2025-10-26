package fr.univartois.butinfo.r304.pacman.model.animated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;

/**
 * Stratégie Clyde : alterne entre chasse et fuite.
 * Chasse Pac-Man quand il est loin, fuit quand il est proche.
 */
public class ClydeStrategy implements FantomeStrategy {
    
    private static final double SPEED = PacmanGame.DEFAULT_SPEED * 0.7;
    private static final int FLEE_DISTANCE = 150;

    @Override
    public void move(Fantomes fantome, long delta) {
        int ghostX = fantome.getX();
        int ghostY = fantome.getY();
        int playerX = fantome.game.getPlayer().getX();
        int playerY = fantome.game.getPlayer().getY();
        
        // Calculer la distance avec Pac-Man
        double distance = Math.sqrt(
            Math.pow(playerX - ghostX, 2) + 
            Math.pow(playerY - ghostY, 2)
        );
        
        int targetX, targetY;
        
        if (distance > FLEE_DISTANCE) {
            // Loin : chasser Pac-Man
            targetX = playerX;
            targetY = playerY;
        } else {
            // Proche : fuir Pac-Man (aller dans la direction opposée)
            targetX = ghostX - (playerX - ghostX);
            targetY = ghostY - (playerY - ghostY);
        }
        
        // Se déplacer vers la cible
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