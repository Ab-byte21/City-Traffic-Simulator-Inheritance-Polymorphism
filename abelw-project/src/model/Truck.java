package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class Truck extends AbstractVehicle {

    private static final int DEATH_TIME = 0;

    public Truck(final int theX, final int theY, final Direction direction) {
        super(theX, theY, direction, DEATH_TIME);
    }

    /**
     * Determines if the truck can pass onto the given terrain with the given light color.
     *
     * @param theTerrain The type of terrain to check.
     * @param theLight The color of the light on the terrain.
     * @return true if the truck can pass onto the terrain; otherwise false.
     */
    @Override
    public boolean canPass(final Terrain theTerrain, final Light theLight) {
        return theTerrain == Terrain.STREET || theTerrain == Terrain.LIGHT || theTerrain == Terrain.CROSSWALK;
    }

    /**
     * Chooses a direction for the truck based on available terrain and preferences.
     * Prioritizes going straight, left, or right. If multiple options are available,
     * picks one randomly. If no preferred directions are available, reverses.
     *
     * @param theNeighbors A map of neighboring terrains.
     * @return the chosen direction.
     */
    @Override
    public Direction chooseDirection(final Map<Direction, Terrain> theNeighbors) {
        List<Direction> possibleDirections = new ArrayList<>();
        if (isValidTerrain(getDirection(), theNeighbors)) {
            possibleDirections.add(getDirection());
        }
        if (isValidTerrain(getDirection().left(), theNeighbors)) {
            possibleDirections.add(getDirection().left());
        }
        if (isValidTerrain(getDirection().right(), theNeighbors)) {
            possibleDirections.add(getDirection().right());
        }
        Collections.shuffle(possibleDirections);

        if (!possibleDirections.isEmpty()) {
            return possibleDirections.get(0);
        }

        return getDirection().reverse();
    }

    /**
     * Checks if the truck can move in the specified direction.
     *
     * @param theDirection The direction to check.
     * @param theNeighbors A map of the neighboring terrain.
     * @return true if the truck can move in the specified direction; otherwise false.
     */
    private boolean isValidTerrain(final Direction theDirection, final Map<Direction, Terrain> theNeighbors) {
        Terrain terrain = theNeighbors.get(theDirection);
        return terrain == Terrain.STREET || terrain == Terrain.LIGHT || terrain == Terrain.CROSSWALK;
    }
}