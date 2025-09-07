package com.afs.tdd;

public class MarsRover {

  private Location location;

  public Location getLocation() {
    return location;
  }

  public MarsRover(Location location) {
    this.location = location;
  }

  public void executeCommand(Command command) {
    String currentDirection = this.location.getDirection().toString();
    if (command == Command.M) {
      switch (currentDirection){
        case "W": this.location.setLocationX(this.getLocation().getLocationX() - 1);break;
        case "E": this.location.setLocationX(this.getLocation().getLocationX() + 1);break;
        case "N": this.location.setLocationY(this.location.getLocationY() + 1) ; break;
        case "S": this.location.setLocationY(this.getLocation().getLocationY() -1);break;
      }
    }else if(command == Command.L){
      switch (currentDirection){
        case "W": this.location.setDirection(Direction.S);break;
        case "E": this.location.setDirection(Direction.N);break;
        case "N": this.location.setDirection(Direction.W); break;
        case "S": this.location.setDirection(Direction.E);break;
      }
    }else if(command == Command.R){
      switch (currentDirection){
        case "W": this.location.setDirection(Direction.N);break;
        case "E": this.location.setDirection(Direction.S);break;
        case "N": this.location.setDirection(Direction.E); break;
        case "S": this.location.setDirection(Direction.W);break;
      }
    }else{
      switch (currentDirection){
        case "W": this.location.setLocationX(this.getLocation().getLocationX() + 1);break;
        case "E": this.location.setLocationX(this.getLocation().getLocationX() - 1);break;
        case "N": this.location.setLocationY(this.location.getLocationY() - 1) ; break;
        case "S": this.location.setLocationY(this.getLocation().getLocationY() +1);break;
      }
    }
  }

}
