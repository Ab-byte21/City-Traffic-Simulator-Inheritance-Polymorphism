package model;
import java.util.Map;

public class Taxi extends AbstractVehicle {

    private static final int DEATH_TIME = 15;
    private int myCrosswalkWaitCount;

    /**
     * Constructs a Taxi at the given coordinates and facing the specified direction.
     *
     * @param theX the starting x-coordinate
     * @param theY the starting y-coordinate
     * @param direction the initial direction
     */
    public Taxi(final int theX, final int theY, final Direction direction) {
        super(theX, theY, direction, DEATH_TIME);
        myCrosswalkWaitCount = 0;
    }

    /**
     * Determines if the Taxi can pass onto the given terrain with the given light color.
     *
     * @param theTerrain The type of terrain to check.
     * @param theLight The color of the light on the terrain.
     * @return true if the Taxi can pass onto the terrain; otherwise false.
     */
    @Override
    public boolean canPass(final Terrain theTerrain, final Light theLight) {
        if (theTerrain == Terrain.STREET || theTerrain == Terrain.LIGHT) {
            return theLight != Light.RED;
        } else if (theTerrain == Terrain.CROSSWALK) {
            if (theLight == Light.RED) {
                if (myCrosswalkWaitCount >= 3) {
                    myCrosswalkWaitCount = 0;
                    return true;
                } else {
                    myCrosswalkWaitCount++;
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Chooses the Taxi's next direction based on neighboring terrain.
     *
     * @param theNeighbors A map of the neighboring terrain.
     * @return The direction the Taxi would like to move.
     */
    @Override
    public Direction chooseDirection(final Map<Direction, Terrain> theNeighbors) {
        // Check if the taxi can go straight, left, or right in that order
        if (isValidTerrain(getDirection(), theNeighbors)) {
            return getDirection();
        } else if (isValidTerrain(getDirection().left(), theNeighbors)) {
            return getDirection().left();
        } else if (isValidTerrain(getDirection().right(), theNeighbors)) {
            return getDirection().right();
        }
        // As a last resort, turn around
        return getDirection().reverse();
    }

    /**
     * Checks if the taxi can move in the specified direction based on the terrain in that direction.
     *
     * @param theDirection The direction to check.
     * @param theNeighbors A map of the neighboring terrain.
     * @return true if the taxi can move in the specified direction; otherwise false.
     */
    private boolean isValidTerrain(final Direction theDirection, final Map<Direction, Terrain> theNeighbors) {
        Terrain terrain = theNeighbors.get(theDirection);
        return terrain == Terrain.STREET || terrain == Terrain.LIGHT || terrain == Terrain.CROSSWALK;
    }

    /**
     * Resets the crosswalk wait counter for the Taxi.
     */
    @Override
    public void reset() {
        super.reset();
        myCrosswalkWaitCount = 0;
    }
}