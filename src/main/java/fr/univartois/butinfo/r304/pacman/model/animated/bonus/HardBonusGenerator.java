package fr.univartois.butinfo.r304.pacman.model.animated.bonus;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;

import java.util.Random;

public class HardBonusGenerator implements BonusGeneratorInterface {

    private static final Random RANDOM = PacmanGame.RANDOM;

    @Override
    public IAnimated generateItem(PacmanGame game, Cell cell, ISpriteStore spriteStore) {
        return null;
    }
}
