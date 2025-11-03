package lotto.service;

import java.util.Map;
import lotto.model.RankType;

public class RankInfo {
    private static final Map<RankType, Integer> matchTable = Map.of(
            RankType.FIRST, 6,
            RankType.SECOND, 5,
            RankType.THIRD, 5,
            RankType.FOURTH, 4,
            RankType.FIFTH, 3,
            RankType.NONE, 0
    );

    public static int getMatchCount(RankType rank) {
        return matchTable.get(rank);
    }
}
