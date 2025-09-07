package com.afs.tdd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class DemoTest {
    @Test
    void should_move_when_executeCommand_given_M() {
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
        Location location = new Location(0,0,Direction.S);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.L);

        Location exceptedLocation = new Location(0, 0, Direction.E);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }

    @Test
    void should_turn_right_when_executeCommand_given_R_with_directionW() {
        Location location = new Location(0,0,Direction.W);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.R);

        Location exceptedLocation = new Location(0, 0, Direction.N);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }

    @Test
    void should_turn_right_when_executeCommand_given_R_with_directionE() {
        Location location = new Location(0,0,Direction.E);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.R);

        Location exceptedLocation = new Location(0, 0, Direction.S);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }

    @Test
    void should_turn_right_when_executeCommand_given_R_with_directionN() {
        Location location = new Location(0,0,Direction.N);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.R);

        Location exceptedLocation = new Location(0, 0, Direction.E);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }

    @Test
    void should_turn_right_when_executeCommand_given_R_with_directionS() {
        Location location = new Location(0,0,Direction.S);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.R);

        Location exceptedLocation = new Location(0, 0, Direction.W);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }

    @Test
    void should_back_when_executeCommand_given_B_with_directionW() {
        Location location = new Location(0,0,Direction.W);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.B);

        Location exceptedLocation = new Location(1, 0, Direction.W);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }

    @Test
    void should_back_when_executeCommand_given_B_with_directionE() {
        Location location = new Location(0,0,Direction.E);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.B);

        Location exceptedLocation = new Location(-1, 0, Direction.E);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }

    @Test
    void should_back_when_executeCommand_given_B_with_directionN() {
        Location location = new Location(0,0,Direction.N);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.B);

        Location exceptedLocation = new Location(0, -1, Direction.N);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }

    @Test
    void should_back_when_executeCommand_given_B_with_directionS() {
        Location location = new Location(0,0,Direction.S);
        MarsRover marsRover = new MarsRover(location);
        marsRover.executeCommand(Command.B);

        Location exceptedLocation = new Location(0, 1, Direction.S);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }

    @Test
    void should_throw_exception_when_executeCommand_given_invalid_commands(){
        Location location = new Location(0,0,Direction.W);
        MarsRover marsRover = new MarsRover(location);
        String commands = "MLRX";
        RuntimeException thrown = assertThrows(RuntimeException.class, () -> {
            marsRover.executeCommands(commands);
        });

        assertEquals("Invalid command: X", thrown.getMessage());
    }

    @Test
    void should_operate_multiple_command_when_executeCommand_given_commands_with_W(){
        Location location = new Location(0,0,Direction.W);
        MarsRover marsRover = new MarsRover(location);
        String commands = "MLRB";
        marsRover.executeCommands(commands);

        Location exceptedLocation = new Location(0, 0, Direction.W);
        assertEquals(exceptedLocation.getLocationX(),marsRover.getLocation().getLocationX());
        assertEquals(exceptedLocation.getLocationY(),marsRover.getLocation().getLocationY());
        assertEquals(exceptedLocation.getDirection(),marsRover.getLocation().getDirection());
    }
}
