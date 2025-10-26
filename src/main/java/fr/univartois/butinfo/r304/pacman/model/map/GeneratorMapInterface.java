package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;

/**
 * Interface for the game map generation
 */
public interface GeneratorMapInterface {

    /**
     * generate a game map
     */
    void generateMap(int width, int height, ISpriteStore spriteStore);

    /**
     * get the game map
     * @return the complete map
     */
    GameMap getMap();
}