package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.ObjectBinding;
import javafx.scene.image.Image;


public class GeneratorMap {

    private GameMap gameMap = new GameMap(22,19);


    public void setCell(){
        Sprite wall = new Sprite(
                Bindings.createObjectBinding(
                        () -> new Image(getClass().getResource("/fr/univartois/butinfo/r304/pacman/sprites/wall.png").toExternalForm())
                )
        ) { @Override
        public void destroy() {
        }
        };


        for(int x=0;x<gameMap.getWidth();x++){
            for(int y=0;y<gameMap.getHeight();y++){
                if (x == 0 || y == 0 || x == gameMap.getWidth() - 1 || y == gameMap.getHeight() - 1) {
                    Cell cell = new Cell(new Wall(wall));
                    gameMap.setAt(x, y, cell);
                }
            }
        }
    }

    public GameMap getMap() {
        return this.gameMap;
    }

}