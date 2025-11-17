package model;

import java.util.Map;
import java.util.Random;

/**
 * Abstract base class for vehicles in the Road Rage simulation.
 * Handles shared functionality like position, direction, death behavior,
 * and image filename selection.
 */
public abstract class AbstractVehicle implements Vehicle {

    // Directions
    private int myX;
    private int myY;
    private Direction myDirection;

    // Initial directions
    private final int myInitialX;
    private final int myInitialY;
    private final Direction myInitialDirection;

    // Death Time
    private final int myDeathTime;
    private boolean isAlive;
    private int deathCount;

    // Shared Random across classes
    protected static final Random RANDOM = new Random();

    /**
     * Constructs an AbstractVehicle with the given starting position,
     * direction, and death time.
     *
     * @param theX Initial x-coordinate of the vehicle.
     * @param theY Initial y-coordinate of the vehicle.
     * @param direction Initial facing direction of the vehicle.
     * @param theDeathTime Number of moves the vehicle remains dead after a collision.
     */
    public AbstractVehicle(final int theX, final int theY, final Direction direction, final int theDeathTime) {
        myX = theX;
        myY = theY;
        myDirection = direction;
        myInitialX = theX;
        myInitialY = theY;
        myInitialDirection = direction;
        myDeathTime = theDeathTime;
        isAlive = true;
        deathCount = 0;
    }

    /**
     * Returns the x-coordinate of the vehicle's position.
     *
     * @return the x-coordinate of the vehicle.
     */
    @Override
    public int getX() {
        return myX;
    }

    /**
     * Returns the y-coordinate of the vehicle's position.
     *
     * @return the y-coordinate of the vehicle.
     */
    @Override
    public int getY() {
        return myY;
    }

    /**
     * Returns the current direction the vehicle is facing.
     *
     * @return the direction of the vehicle.
     */
    @Override
    public Direction getDirection() {
        return myDirection;
    }

    /**
     * Returns the death time, which is the number of moves the vehicle remains dead after a collision.
     *
     * @return the death time of the vehicle.
     */
    @Override
    public int getDeathTime() {
        return myDeathTime;
    }

    /**
     * Checks if the vehicle is currently alive.
     *
     * @return true if the vehicle is alive; false if it is dead.
     */
    @Override
    public boolean isAlive() {
        return isAlive;
    }

    /**
     * Handles collision behavior. If this vehicle is alive and collides with another vehicle
     * that has a shorter death time, this vehicle "dies" and will remain dead for the duration
     * of its death time.
     *
     * @param theOther the other vehicle involved in the collision.
     */
    @Override
    public void collide(final Vehicle theOther) {
        if (isAlive && theOther.isAlive() && theOther.getDeathTime() < getDeathTime()) {
            isAlive = false;
            deathCount = 0;
        }
    }

    /**
     * Returns the filename for the vehicle's image. If the vehicle is alive, it returns
     * a standard filename; if dead, it appends "_dead" to the filename.
     *
     * @return the image file name for the vehicle.
     */
    @Override
    public String getImageFileName() {
        return getClass().getSimpleName().toLowerCase() + (isAlive ? ".gif" : "_dead.gif");
    }

    /**
     * Called to increment the death counter while the vehicle is dead. Once the death counter
     * reaches the death time, the vehicle is revived.
     */
    @Override
    public void poke() {
        if (!isAlive) {
            deathCount++;
            if (deathCount >= myDeathTime) {
                revive();
            }
        }
    }

    /**
     * Revives the vehicle after it has been dead for its death time, setting it back to an
     * alive state and giving it a random direction.
     */
    private void revive() {
        isAlive = true;
        myDirection = Direction.random();
    }

    /**
     * Resets the vehicle's position, direction, and state to the initial configuration,
     * making it alive and resetting the death counter.
     */
    @Override
    public void reset() {
        myX = myInitialX;
        myY = myInitialY;
        myDirection = myInitialDirection;
        isAlive = true;
        deathCount = 0;
    }

    /**
     * Sets the vehicle's current direction.
     *
     * @param theDir the direction to set.
     */
    @Override
    public void setDirection(final Direction theDir) {
        myDirection = theDir;
    }

    /**
     * Sets the vehicle's x-coordinate.
     *
     * @param theX the x-coordinate to set.
     */
    @Override
    public void setX(final int theX) {
        myX = theX;
    }

    /**
     * Sets the vehicle's y-coordinate.
     *
     * @param theY the y-coordinate to set.
     */
    @Override
    public void setY(final int theY) {
        myY = theY;
    }

    /**
     * Determines the direction the vehicle should move based on its neighbors.
     * Each subclass must implement this method to provide vehicle-specific logic.
     *
     * @param theNeighbors a map of neighboring terrains.
     * @return the chosen direction.
     */
    @Override
    public abstract Direction chooseDirection(Map<Direction, Terrain> theNeighbors);

    /**
     * Determines if the vehicle can pass over a given terrain based on the terrain type
     * and traffic light color. Each subclass must implement this method.
     *
     * @param theTerrain the terrain type to check.
     * @param theLight the color of the light on the terrain.
     * @return true if the vehicle can pass; false otherwise.
     */
    @Override
    public abstract boolean canPass(Terrain theTerrain, Light theLight);

    /**
     * Returns a string representation of the vehicle, including its class name, position,
     * and direction.
     *
     * @return a string representation of the vehicle.
     */
    @Override
    public String toString() {
        return getClass().getSimpleName() + " at (" + myX + ", " + myY + ") facing " + myDirection;
    }
}