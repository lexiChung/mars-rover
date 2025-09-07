package com.afs.tdd;

public class MarsRover {

  private Location location;

  public Location getLocation() {
    return location;
  }

  public MarsRover(Location location) {
    this.location = location;
  }

  public void executeCommand(Command command){
    Direction direction = this.location.getDirection();
    switch (command){
      case M: move(direction);break;
      case L: turnLeft(direction);break;
      case R: turnRight(direction);break;
      case B: moveBack(direction);break;
    }
  }

  public void executeCommands(String commands){
    for (char commandChar : commands.toCharArray()) {
      if(commandChar!='M'&&commandChar!='L'&&commandChar!='R'&&commandChar!='B'){
        throw new RuntimeException("Invalid command: " + commandChar);
      }
    }
  }

  private void moveBack(Direction direction) {
    switch (direction){
      case W: this.location.setLocationX(this.getLocation().getLocationX() + 1);break;
      case E: this.location.setLocationX(this.getLocation().getLocationX() - 1);break;
      case N: this.location.setLocationY(this.location.getLocationY() - 1) ; break;
      case S: this.location.setLocationY(this.getLocation().getLocationY() +1);break;
    }
  }

  private void turnRight(Direction direction) {
    switch (direction){
      case W: this.location.setDirection(Direction.N);break;
      case E: this.location.setDirection(Direction.S);break;
      case N: this.location.setDirection(Direction.E); break;
      case S: this.location.setDirection(Direction.W);break;
    }
  }

  private void turnLeft(Direction direction) {
    switch (direction){
      case W: this.location.setDirection(Direction.S);break;
      case E: this.location.setDirection(Direction.N);break;
      case N: this.location.setDirection(Direction.W); break;
      case S: this.location.setDirection(Direction.E);break;
    }
  }

  private void move(Direction direction) {
    switch (direction){
      case W: this.location.setLocationX(this.getLocation().getLocationX() - 1);break;
      case E: this.location.setLocationX(this.getLocation().getLocationX() + 1);break;
      case N: this.location.setLocationY(this.location.getLocationY() + 1) ; break;
      case S: this.location.setLocationY(this.getLocation().getLocationY() -1);break;
    }
  }

}
