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


    @Test
    void should_move_when_executeCommand_given_M_with_directionS() {
        //given M
        Location location = new Location(0,0,Direction.S);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.M);

        Location exceptedLocation = new Location(0, -1, Direction.S);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }

    @Test
    void should_move_when_executeCommand_given_M_with_directionW() {
        //given M
        Location location = new Location(0,0,Direction.W);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.M);

        Location exceptedLocation = new Location(-1, 0, Direction.W);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }

    @Test
    void should_move_when_executeCommand_given_M_with_directionE() {
        //given M
        Location location = new Location(0,0,Direction.E);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.M);

        Location exceptedLocation = new Location(1, 0, Direction.E);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }

    @Test
    void should_turn_left_when_executeCommand_given_L() {
        //given M
        Location location = new Location(0,0,Direction.E);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.L);

        Location exceptedLocation = new Location(0, 0, Direction.N);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }

    @Test
    void should_turn_left_when_executeCommand_given_L_with_directionW() {
        //given M
        Location location = new Location(0,0,Direction.W);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.L);

        Location exceptedLocation = new Location(0, 0, Direction.S);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }

    @Test
    void should_turn_left_when_executeCommand_given_L_with_directionN() {
        //given M
        Location location = new Location(0,0,Direction.N);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.L);

        Location exceptedLocation = new Location(0, 0, Direction.W);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }

    @Test
    void should_turn_left_when_executeCommand_given_L_with_directionS() {
        //given M
        Location location = new Location(0,0,Direction.S);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.L);

        Location exceptedLocation = new Location(0, 0, Direction.E);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }
}
