package fr.univartois.butinfo.r304.pacman.model.animated.levels;

import fr.univartois.butinfo.r304.pacman.model.animated.bonus.BonusGeneratorInterface;
import fr.univartois.butinfo.r304.pacman.model.animated.bonus.MediumBonusGenerator;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.BlinkyStrategy;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.ClydeStrategy;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.FantomeStrategy;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.PinkyInkyStrategy;
import fr.univartois.butinfo.r304.pacman.model.map.GeneratorMapInterface;
import fr.univartois.butinfo.r304.pacman.model.map.GeneratorWallMap;

public class MediumLevelFactory implements LevelFactoryGenerator {

    private final FantomeStrategy[] mediumStrategies = {
            new BlinkyStrategy(),
            new PinkyInkyStrategy(),
            new ClydeStrategy(),
            new PinkyInkyStrategy()
    };

    @Override
    public GeneratorMapInterface createMapGenerator() {
        return new GeneratorWallMap();
    }

    @Override
    public FantomeStrategy createGhostStrategy(int ghostIndex) {
        return mediumStrategies[ghostIndex % mediumStrategies.length];
    }

    @Override
    public BonusGeneratorInterface createBonusGenerator() {
        return new MediumBonusGenerator();
    }
}
