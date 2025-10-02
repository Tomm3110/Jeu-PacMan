package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.ObjectBinding;
import javafx.scene.image.Image;


public class GeneratorMap {

    private GameMap gameMap = new GameMap(21,19); //instance de GameMap avec la hauteur et la largeur


    public void generateCells(){
        Sprite wall = new Sprite(
                Bindings.createObjectBinding(       //crée un objet de type Sprite avec l'image mur
                        () -> new Image(getClass().getResource("/fr/univartois/butinfo/r304/pacman/sprites/wall.png").toExternalForm())
                )
        ) { @Override
        public void destroy() {
        }
        };

        Sprite path = new Sprite(
                Bindings.createObjectBinding(       //crée un objet de type Sprite avec l'image chemin
                        () -> new Image(getClass().getResource("/fr/univartois/butinfo/r304/pacman/sprites/path.png").toExternalForm())
                )
        ) { @Override
        public void destroy() {
        }
        };


        for(int x=0;x<gameMap.getWidth();x++){ //place des murs tout autour de la map
            for(int y=0;y<gameMap.getHeight();y++){
                if (x == 0 || y == 0 || x == gameMap.getWidth() - 1 || y == gameMap.getHeight() - 1) {
                    Cell wallCell = new Cell(new Wall(wall));
                    gameMap.setAt(x, y, wallCell);
                }
            }
        }

        int[][] walls = { //position de chaque murs du labyrinthe sur la map
                {1,2},{1,3},{1,7},{1,9},{1,11},{1,13},
                {2,5},{2,7},{2,9},{2,11},{2,13},{2,15},{2,17},{2,18},
                {3,2},{3,3},{3,4},{3,5},{3,7},{3,8},{3,9},{3,11},{3,12},{3,13},{3,15},{3,17},{3,18},
                {4,5},
                {5,2},{5,3},{5,5},{5,7},{5,8},{5,9},{5,2},{5,11},{5,12},{5,13},{5,14},{5,15},{5,17},{5,18},{5,19},
                {6,2},{6,13},{6,17},{6,18},
                {7,2},{7,4},{7,5},{7,7},{7,9},{7,10},{7,11},{7,13},{7,15},{7,17},{7,18},{7,19},{7,17},{7,18},
                {8,7},{8,9},{8,11},{8,15},
                {9,2},{9,3},{9,5},{9,6},{9,7},{9,9},{9,11},{9,13},{9,14},{9,15},{9,18},{9,19},
                {10,2},{10,3},{10,7},{10,9},{10,11},{10,15},{10,17},{10,18},{10,19},
                {11,2},{11,3},{11,5},{11,7},{11,9},{11,10},{11,11},{11,13},{11,15},{11,17},{11,18},{11,19},
                {12,13},{12,17},{12,18},
                {13,2},{13,3},{13,4},{13,7},{13,8},{13,9},{13,11},{13,12},{13,13},{13,14},{13,15},{13,17},{13,18},{13,19},{13,17},{13,18},
                {14,3},
                {15,5},{15,7},{15,8},{15,9},{15,11},{15,12},{15,13},{15,15},{15,17},{15,18},
                {16,2},{16,3},{16,4},{16,5},{16,7},{16,9},{16,11},{16,13},{16,15},{16,17},{16,18},
                {17,7},{17,9},{17,11},{17,13}
        };
        for (int[] pos : walls) {
            int x = pos[0];
            int y = pos[1];
            Cell cell = new Cell(new Wall(wall));
            gameMap.setAt(x, y, cell);
        }
        for(int x=0;x<gameMap.getWidth();x++) { //place des murs tout autour de la map
            for (int y = 0; y < gameMap.getHeight(); y++) {
                Cell cell = gameMap.getAt(x, y); // récupère la cellule existante
                if (cell == null) {
                    // si la case est vide, on met un chemin
                    Cell pathCell = new Cell(path);
                    gameMap.setAt(x, y, pathCell);
                    }
            }
        }

    }

    public GameMap getMap() {
        return this.gameMap; //return la map entière
    }

}