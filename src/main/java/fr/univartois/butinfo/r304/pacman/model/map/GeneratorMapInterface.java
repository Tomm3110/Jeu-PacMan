package fr.univartois.butinfo.r304.pacman.model.map;

/**
 * Interface for the game map generation
 */
public interface GeneratorMapInterface {

    /**
     * generate a game map
     */
    void generateMap();

    /**
     * get the game map
     * @return the complete map
     */
    GameMap getMap();
}