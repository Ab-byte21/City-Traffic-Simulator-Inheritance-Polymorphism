package model;
import java.util.Map;

public class Bicycle extends AbstractVehicle {

    private static final int DEATH_TIME = 35;

    /**
     * Constructs a Bicycle at the given coordinates and facing the specified direction.
     *
     * @param theX the starting x-coordinate
     * @param theY the starting y-coordinate
     * @param direction the initial direction
     */
    public Bicycle(final int theX, final int theY, final Direction direction) {
        super(theX, theY, direction, DEATH_TIME);
    }

    /**
     * Determines if the Bicycle can pass onto the given terrain with the given light color.
     *
     * @param theTerrain The type of terrain to check.
     * @param theLight The color of the light on the terrain.
     * @return true if the Bicycle can pass onto the terrain; otherwise false.
     */
    @Override
    public boolean canPass(final Terrain theTerrain, final Light theLight) {
        if (theTerrain == Terrain.TRAIL || theTerrain == Terrain.STREET || theTerrain == Terrain.LIGHT || theTerrain == Terrain.CROSSWALK) {
            if (theTerrain == Terrain.LIGHT && theLight != Light.GREEN) {
                return false;
            }
            if (theTerrain == Terrain.CROSSWALK && (theLight == Light.RED || theLight == Light.YELLOW)) {
                return false;
            }
            return true;
        }
        return false;
    }

    /**
     * Chooses the Bicycle's next direction based on neighboring terrain.
     *
     * @param theNeighbors A map of the neighboring terrain.
     * @return The direction the Bicycle would like to move.
     */
    @Override
    public Direction chooseDirection(final Map<Direction, Terrain> theNeighbors) {
        if (theNeighbors.get(getDirection()) == Terrain.TRAIL) {
            return getDirection();
        }

        if (theNeighbors.get(getDirection().left()) == Terrain.TRAIL) {
            return getDirection().left();
        }

        if (theNeighbors.get(getDirection().right()) == Terrain.TRAIL) {
            return getDirection().right();
        }

        if (isValidTerrain(getDirection(), theNeighbors)) {
            return getDirection();
        } else if (isValidTerrain(getDirection().left(), theNeighbors)) {
            return getDirection().left();
        } else if (isValidTerrain(getDirection().right(), theNeighbors)) {
            return getDirection().right();
        }

        return getDirection().reverse();
    }

    /**
     * Checks if the bicycle can move in the specified direction based on the terrain in that direction.
     *
     * @param theDirection The direction to check.
     * @param theNeighbors A map of the neighboring terrain.
     * @return true if the bicycle can move in the specified direction; otherwise false.
     */
    private boolean isValidTerrain(final Direction theDirection, final Map<Direction, Terrain> theNeighbors) {
        Terrain terrain = theNeighbors.get(theDirection);
        return terrain == Terrain.STREET || terrain == Terrain.LIGHT || terrain == Terrain.CROSSWALK || terrain == Terrain.TRAIL;
    }
}