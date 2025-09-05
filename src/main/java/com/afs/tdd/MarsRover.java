package com.afs.tdd;

import static java.nio.file.Files.move;

public class MarsRover {

  private Location location;

  public Location getLocation() {
    return location;
  }

  public MarsRover(Location location) {
    this.location = location;
  }

  public void executeCommand(Command command) {
    if (command == Command.M) {
      String currentDirection = this.location.getDirection().toString();
      switch (currentDirection){
        case "W": this.location.setLocationX(this.getLocation().getLocationX() - 1);break;
        case "E": this.location.setLocationX(this.getLocation().getLocationX() + 1);break;
        case "N": this.location.setLocationY(this.location.getLocationY() + 1) ; break;
        case "S": this.location.setLocationY(this.getLocation().getLocationY() -1);break;
      }
    }
  }
}
