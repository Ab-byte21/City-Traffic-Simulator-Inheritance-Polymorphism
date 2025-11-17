package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import model.Direction;
import model.Light;
import model.Terrain;
import model.Truck;

public class TruckTest {

    /**
     * The truck instance used in tests.
     */
    private Truck myTruck;

    /**
     * The number of times to test randomness in direction choice.
     */
    private static final int TRIES_FOR_RANDOMNESS = 50;

    /**
     * Sets up a truck for testing before each test.
     */
    @BeforeEach
    public void setUp() {
        myTruck = new Truck(0, 0, Direction.NORTH);
    }

    /**
     * Test the constructor for correct initialization.
     */
    @Test
    public void testTruckConstructor() {
        final Truck truck = new Truck(10, 11, Direction.NORTH);
        assertEquals(10, truck.getX(), "Truck x coordinate not initialized correctly!");
        assertEquals(11, truck.getY(), "Truck y coordinate not initialized correctly!");
        assertEquals(Direction.NORTH, truck.getDirection(), "Truck direction not initialized correctly!");
        assertTrue(truck.isAlive(), "Truck should be alive at the beginning!");
    }

    /**
     * Test if the Truck can pass on valid terrains with different light conditions.
     */
    @Test
    public void testCanPass() {
        // Trucks can pass STREET, LIGHT, and CROSSWALK under any light condition
        for (final Terrain terrain : new Terrain[]{Terrain.STREET, Terrain.LIGHT, Terrain.CROSSWALK}) {
            for (final Light light : Light.values()) {
                assertTrue(myTruck.canPass(terrain, light),
                        "Truck should be able to pass " + terrain + " with light " + light);
            }
        }

        // Trucks should not be able to pass other terrain types like WALL or GRASS
        for (final Terrain terrain : new Terrain[]{Terrain.WALL, Terrain.GRASS, Terrain.TRAIL}) {
            for (final Light light : Light.values()) {
                assertFalse(myTruck.canPass(terrain, light),
                        "Truck should NOT be able to pass " + terrain + " with light " + light);
            }
        }
    }

    /**
     * Test collision behavior: trucks should survive any collision.
     */
    @Test
    public void testCollide() {
        final Truck otherTruck = new Truck(1, 1, Direction.SOUTH);
        myTruck.collide(otherTruck);
        assertTrue(myTruck.isAlive(), "Truck should survive collision with another truck!");

        // Simulate collision with various other vehicles; truck should remain alive
        final Map<Direction, Terrain> neighbors = new HashMap<>();
        neighbors.put(Direction.NORTH, Terrain.STREET);
        myTruck.collide(new Truck(1, 1, Direction.NORTH)); // Example with another truck
        assertTrue(myTruck.isAlive(), "Truck should survive any collision!");
    }

    /**
     * Test the Truck's direction choice logic.
     */
    @Test
    public void testChooseDirection() {
        // Test scenario where Truck should prefer to go straight
        final Map<Direction, Terrain> neighbors = new HashMap<>();
        neighbors.put(Direction.NORTH, Terrain.STREET);
        neighbors.put(Direction.WEST, Terrain.GRASS);
        neighbors.put(Direction.EAST, Terrain.GRASS);
        neighbors.put(Direction.SOUTH, Terrain.GRASS);
        assertEquals(Direction.NORTH, myTruck.chooseDirection(neighbors),
                "Truck should prefer to go straight when possible!");

        // Test scenario where Truck should turn left when straight is not an option
        neighbors.put(Direction.NORTH, Terrain.WALL);
        neighbors.put(Direction.WEST, Terrain.STREET);
        assertEquals(Direction.WEST, myTruck.chooseDirection(neighbors),
                "Truck should turn left when it can't go straight!");

        // Test scenario where Truck should turn right when straight and left are not options
        neighbors.put(Direction.WEST, Terrain.WALL);
        neighbors.put(Direction.EAST, Terrain.STREET);
        assertEquals(Direction.EAST, myTruck.chooseDirection(neighbors),
                "Truck should turn right when it can't go straight or left!");

        // Test scenario where Truck should reverse when no other option is available
        neighbors.put(Direction.NORTH, Terrain.WALL);
        neighbors.put(Direction.WEST, Terrain.WALL);
        neighbors.put(Direction.EAST, Terrain.WALL);
        neighbors.put(Direction.SOUTH, Terrain.STREET);
        assertEquals(Direction.SOUTH, myTruck.chooseDirection(neighbors),
                "Truck should reverse when no other direction is available!");
    }

    /**
     * Test randomness of direction choice when multiple valid directions are available.
     */

    @Test
    public void testChooseDirectionRandomness() {
        final Map<Direction, Terrain> neighbors = new HashMap<>();
        neighbors.put(Direction.NORTH, Terrain.STREET);
        neighbors.put(Direction.WEST, Terrain.STREET);
        neighbors.put(Direction.EAST, Terrain.STREET);
        neighbors.put(Direction.SOUTH, Terrain.WALL);

        boolean wentNorth = false;
        boolean wentWest = false;
        boolean wentEast = false;

        // Increase number of trials to improve likelihood of hitting all directions
        final int extendedTries = TRIES_FOR_RANDOMNESS * 4;

        for (int i = 0; i < extendedTries; i++) {
            final Direction chosen = myTruck.chooseDirection(neighbors);
            if (chosen == Direction.NORTH) {
                wentNorth = true;
            } else if (chosen == Direction.WEST) {
                wentWest = true;
            } else if (chosen == Direction.EAST) {
                wentEast = true;
            }

            // Break early if all directions have been chosen
            if (wentNorth && wentWest && wentEast) {
                break;
            }
        }

        // Now assert that all directions were chosen at least once
        assertTrue(wentNorth && wentWest && wentEast,
                "Truck should choose randomly among all valid directions!");
    }
}