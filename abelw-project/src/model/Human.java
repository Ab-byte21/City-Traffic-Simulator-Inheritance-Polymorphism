package model;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class Human extends AbstractVehicle {

    private static final int DEATH_TIME = 45;
    private static final Random RANDOM = new Random();

    /**
     * Constructs a Human at the given coordinates and facing the specified direction.
     *
     * @param theX the starting x-coordinate
     * @param theY the starting y-coordinate
     * @param theDir the initial direction
     */
    public Human(final int theX, final int theY, final Direction theDir) {
        super(theX, theY, theDir, DEATH_TIME);
    }

    /**
     * Determines if the Human can pass onto the given terrain with the given light color.
     *
     * @param theTerrain The type of terrain to check.
     * @param theLight The color of the light on the terrain.
     * @return true if the Human can pass onto the terrain; otherwise false.
     */
    @Override
    public boolean canPass(final Terrain theTerrain, final Light theLight) {
        return isValidTerrain(theTerrain, theLight);
    }

    /**
     * Checks if the specified terrain is valid for the human to traverse given the light condition.
     *
     * @param theTerrain The terrain type.
     * @param theLight The light condition.
     * @return true if the terrain is GRASS or a CROSSWALK (under valid light conditions), false otherwise.
     */
    private boolean isValidTerrain(final Terrain theTerrain, final Light theLight) {
        if (theTerrain == Terrain.GRASS) {
            return true;
        } else if (theTerrain == Terrain.CROSSWALK) {
            return theLight != Light.GREEN;
        }
        return false;
    }

    /**
     * Chooses the Human's next direction based on neighboring terrain.
     *
     * @param theNeighbors A map of the neighboring terrain.
     * @return The direction the Human would like to move.
     */
    @Override
    public Direction chooseDirection(final Map<Direction, Terrain> theNeighbors) {
        for (Direction dir : Direction.values()) {
            if (theNeighbors.get(dir) == Terrain.CROSSWALK && dir != getDirection().reverse()) {
                return dir;
            }
        }

        List<Direction> validDirections = new ArrayList<>();
        for (Direction dir : new Direction[]{getDirection(), getDirection().left(), getDirection().right()}) {
            if (theNeighbors.get(dir) == Terrain.GRASS || theNeighbors.get(dir) == Terrain.CROSSWALK) {
                validDirections.add(dir);
            }
        }

        if (!validDirections.isEmpty()) {
            return validDirections.get(RANDOM.nextInt(validDirections.size()));
        }
        return getDirection().reverse();
    }
}