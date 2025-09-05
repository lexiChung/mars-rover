package com.afs.tdd;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DemoTest {
    @Test
    void should_move_when_executeCommand_given_M() {
        //given M
        Location location = new Location(0,0,Direction.N);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.M);

        Location exceptedLocation = new Location(0, 1, Direction.N);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }


}
