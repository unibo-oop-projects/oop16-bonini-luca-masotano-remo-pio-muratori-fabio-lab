package model.entities;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public enum EnemyType {

    TURRET, TANK, BOSS;

    private static final List<EnemyType> VALUES = Collections.unmodifiableList(Arrays.asList(TURRET, TANK));
    private static final Random RANDOM = new Random();

    public static EnemyType getRandomEnemy() {
        return VALUES.get(RANDOM.nextInt(VALUES.size()));
    }

}