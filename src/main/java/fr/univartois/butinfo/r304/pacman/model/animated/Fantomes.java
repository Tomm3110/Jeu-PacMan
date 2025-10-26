package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class Fantomes extends AbstractAnimated {
    private Couleur couleur;
    private FantomeStrategy strategy;
    
    // Compteur pour détecter le blocage
    private int blockedFrames = 0;
    private static final int MAX_BLOCKED_FRAMES = 3; // Si bloqué pendant 3 frames, forcer changement
    
    // Dernière position connue
    private int lastX = 0;
    private int lastY = 0;

    public enum Couleur {
        ROUGE, BLEU, ORANGE, ROSE
    }

    public Fantomes(PacmanGame game, double xPosition, double yPosition, 
                    Sprite sprite, Couleur couleur, FantomeStrategy strategy) {
        super(game, xPosition, yPosition, sprite);
        this.couleur = couleur;
        this.strategy = strategy;
        this.lastX = (int) xPosition;
        this.lastY = (int) yPosition;
    }

    public static String getSpriteIdentifier(Couleur couleur) {
        return switch (couleur) {
            case ROUGE -> "ghosts/red/1";  
            case BLEU -> "ghosts/blue/1";
            case ORANGE -> "ghosts/orange/1";
            case ROSE -> "ghosts/pink/1";
        };
    }

    @Override
    public void onSpawn() {
        lastX = getX();
        lastY = getY();
        blockedFrames = 0;
    }

    @Override
    public boolean onStep(long delta) {
        // Appeler la stratégie pour calculer la direction souhaitée
        if (strategy != null) {
            strategy.move(this, delta);
        }
        
        // Essayer de se déplacer
        boolean moved = super.onStep(delta);
        
        // Vérifier si on a vraiment bougé
        int currentX = getX();
        int currentY = getY();
        boolean actuallyMoved = (currentX != lastX || currentY != lastY);
        
        if (!actuallyMoved && (horizontalSpeed != 0 || verticalSpeed != 0)) {
            // On est bloqué : on essaie de bouger mais on ne bouge pas
            blockedFrames++;
            
            if (blockedFrames >= MAX_BLOCKED_FRAMES) {
                // Bloqué trop longtemps, forcer un changement de direction
                tryAlternativeDirection();
                blockedFrames = 0;
            }
        } else {
            // On bouge normalement, réinitialiser le compteur
            blockedFrames = 0;
        }
        
        // Mettre à jour la dernière position
        lastX = currentX;
        lastY = currentY;
        
        return moved;
    }
    
    /**
     * Essaie une direction alternative quand bloqué.
     * Teste toutes les directions jusqu'à en trouver une libre.
     */
    private void tryAlternativeDirection() {
        double speed = PacmanGame.DEFAULT_SPEED * 0.8;
        
        // Liste des 4 directions possibles à essayer
        double[][] directions = {
            {speed, 0},    // Droite
            {-speed, 0},   // Gauche
            {0, speed},    // Bas
            {0, -speed}    // Haut
        };
        
        // Essayer chaque direction
        for (double[] dir : directions) {
            // Tester si cette direction est libre
            if (canMoveInDirection(dir[0], dir[1])) {
                setHorizontalSpeed(dir[0]);
                setVerticalSpeed(dir[1]);
                return; // Direction trouvée, sortir
            }
        }
        
        // Si aucune direction n'est libre, rester sur place
        setHorizontalSpeed(0);
        setVerticalSpeed(0);
    }
    
    /**
     * Vérifie si on peut se déplacer dans une direction donnée.
     * Simule un petit mouvement pour voir si ça heurte un mur.
     */
    private boolean canMoveInDirection(double speedX, double speedY) {
        int spriteSize = game.getSpriteStore().getSpriteSize();
        
        // Position future si on se déplace dans cette direction (1/4 de cellule)
        int testDistance = spriteSize / 4;
        int futureX = getX() + (int)(Math.signum(speedX) * testDistance);
        int futureY = getY() + (int)(Math.signum(speedY) * testDistance);
        
        try {
            // Vérifier les 4 coins du fantôme à la position future
            int margin = 3;
            return game.getCellAt(futureX + margin, futureY + margin).isEmpty() &&
                   game.getCellAt(futureX + getWidth() - margin, futureY + margin).isEmpty() &&
                   game.getCellAt(futureX + margin, futureY + getHeight() - margin).isEmpty() &&
                   game.getCellAt(futureX + getWidth() - margin, futureY + getHeight() - margin).isEmpty();
        } catch (Exception e) {
            return false; // Hors limites
        }
    }

    public Couleur getCouleur() {
        return couleur;
    }

    public void setCouleur(Couleur couleur) {
        this.couleur = couleur;
    }

    public void setStrategy(FantomeStrategy strategy) {
        this.strategy = strategy;
    }
}