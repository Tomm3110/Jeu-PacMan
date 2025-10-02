package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.ObjectBinding;
import javafx.scene.image.Image;


public class GeneratorMap {

    private final int width;
    private final int height;
    private final GameMap gameMap;

    private final Sprite wall;
    private final Sprite path;

    public GeneratorMap(int width, int height) {
        this.width = width;
        this.height = height;
        this.gameMap = new GameMap(height, width);

        this.wall = createSprite("wall.png");
        this.path = createSprite("path.png");
    }


    /**
     *
     * renvoie une image
     * @param name : chemin ou mur
     */
    private Sprite createSprite(String name) {
        return new Sprite(
                Bindings.createObjectBinding(() ->
                        new Image(getClass().getResource(
                                "/fr/univartois/butinfo/r304/pacman/sprites/" + name
                        ).toExternalForm())
                )
        ) {
            @Override
            public void destroy() { }
        };
    }

    /**
     * Génère une carte : murs sur les bords, chemins ailleurs.
     */
    public void generateMap() {
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                if (row == 0 || row == height - 1 || col == 0 || col == width - 1) {
                    gameMap.setAt(row, col, new Cell(new Wall(wall)));
                } else {
                    gameMap.setAt(row, col, new Cell(path));
                }
            }
        }
    }

    /**
     * Génére n murs aléatoires sur la carte
     * @param nbWalls : nombre de murs sur la map placés aléatoirement
     */
    public void addRandomWalls(int nbWalls) {
        for (int i = 0; i < nbWalls; i++) {
            int row = 1 + (int)(Math.random() * (height - 2)); // évite les bords
            int col = 1 + (int)(Math.random() * (width - 2));
            Cell cell = gameMap.getAt(row, col);
            if (cell.isEmpty()) {                  // on ne met un mur que si la case est vide
                gameMap.setAt(row, col, new Cell(new Wall(wall)));
            }
        }
    }


    public GameMap getMap() {
        return this.gameMap; //return la map entière
    }

}