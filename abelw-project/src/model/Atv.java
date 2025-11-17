package model;

import java.util.Map;

public class Atv extends AbstractVehicle {

    private static final int DEATH_TIME = 25;

    /**
     * Constructs an ATV at the given coordinates and facing the specified direction.
     *
     * @param theX the starting x-coordinate
     * @param theY the starting y-coordinate
     * @param direction the initial direction
     */
    public Atv(final int theX, final int theY, final Direction direction) {
        super(theX, theY, direction, DEATH_TIME);
    }

    /**
     * Determines if the ATV can pass onto the given terrain with the given light color.
     *
     * @param theTerrain The type of terrain to check.
     * @param theLight The color of the light on the terrain.
     * @return true if the ATV can pass onto the terrain; otherwise false.
     */
    @Override
    public boolean canPass(final Terrain theTerrain, final Light theLight) {
        return theTerrain != Terrain.WALL;
    }

    /**
     * Chooses the ATV's next direction based on neighboring terrain.
     *
     * @param theNeighbors A map of the neighboring terrain.
     * @return The direction the ATV would like to move.
     */
    @Override
    public Direction chooseDirection(final Map<Direction, Terrain> theNeighbors) {
        Direction chosenDirection = getDirection();

        // Attempt to go straight, left, or right in a random order without reversing
        for (int i = 0; i < 3; i++) {
            Direction directionOption = switch (RANDOM.nextInt(3)) {
                case 0 -> getDirection();
                case 1 -> getDirection().left();
                default -> getDirection().right();
            };

            if (canPass(theNeighbors.get(directionOption), Light.GREEN)) {
                chosenDirection = directionOption;
                break;
            }
        }

        return chosenDirection;
    }


}