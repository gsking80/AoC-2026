package king.greg.aoc2026;

import java.util.List;

public record Day03 (List<String> map) {

    public int squares(final boolean rotate) {
        int squareCount = 0;
        int yBound = map.size();
        for (int y = 0; y < yBound; y++) {
            int xBound = map.get(y).length();
            for (int x = 0; x < xBound; x++) {
                if (map.get(y).charAt(x) == '#') {
                    for (int sizeX = 1; (sizeX + x < xBound) && (sizeX + y < yBound); sizeX++) {
                        for (int sizeY = 0; (rotate ? ((sizeY + sizeX + y < yBound) && (x - sizeY >= 0)) : sizeY < 1); sizeY++) {
                            if (map.get(y+sizeY).charAt(x + sizeX) == '#'
                                    && map.get(y + sizeX + sizeY).charAt(x + sizeX - sizeY) == '#'
                                    && map.get(y + sizeX).charAt(x - sizeY) == '#') {
                                squareCount++;
                            }
                        }
                    }
                }
            }
        }
        return squareCount;
    }

}
