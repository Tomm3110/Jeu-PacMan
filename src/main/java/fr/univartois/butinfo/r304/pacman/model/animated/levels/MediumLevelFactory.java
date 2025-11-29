package fr.univartois.butinfo.r304.pacman.model.animated.levels;

import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.FantomeStrategy;
import fr.univartois.butinfo.r304.pacman.model.map.GeneratorMapInterface;

public class MediumLevelFactory implements LevelFactoryGenerator {
    @Override
    public GeneratorMapInterface createMapGenerator() {
        return null;
    }

    @Override
    public FantomeStrategy createGhostStrategy(int ghostIndex) {
        return null;
    }

    @Override
    public BonusGeneratorInterface createBonusGenerator() {
        return null;
    }
}
