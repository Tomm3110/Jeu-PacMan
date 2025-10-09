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
                                "/fr/univartois/butinfo/r304/pacman/view/sprites/" + name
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
        // Lignes horizontales avec trous
        int espaceLignes = 5;
        for (int row = 2; row < height - 2; row += espaceLignes) {
            int nbTrous = 1 + (int)(Math.random() * 2);
            for (int col = 2; col < width - 2; col++) {
                gameMap.setAt(row, col, new Cell(new Wall(wall)));
            }
            // on perce quelques trous
            for (int t = 0; t < nbTrous; t++) {
                int trou = 1 + (int)(Math.random() * (width - 2));
                gameMap.setAt(row, trou, new Cell(path));
            }
        }

        // Lignes verticales décalées
        int espaceColonnes = 7;
        for (int col = 2; col < width - 2; col += espaceColonnes) {
            int nbTrous = 1 + (int)(Math.random() * 2);
            for (int row = 2; row < height - 2; row++) {
                // on saute les zones déjà proches des lignes horizontales
                if (row % espaceLignes != 0) {
                    gameMap.setAt(row, col, new Cell(new Wall(wall)));
                }
            }
            // on perce des passages verticaux
            for (int t = 0; t < nbTrous; t++) {
                int trou = 1 + (int)(Math.random() * (height - 2));
                gameMap.setAt(trou, col, new Cell(path));
            }
        }
    }


    public GameMap getMap() {
        return this.gameMap; //return la map entière
    }

}