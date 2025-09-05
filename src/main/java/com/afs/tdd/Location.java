package com.afs.tdd;

public class Location {
  private  int locationX;
  private  int locationY;

  public void setLocationX(int locationX) {
    this.locationX = locationX;
  }

  public void setLocationY(int locationY) {
    this.locationY = locationY;
  }

  public void setDirection(Direction direction) {
    this.direction = direction;
  }

  private  Direction direction;

  public int getLocationX() {
    return locationX;
  }

  public int getLocationY() {
    return locationY;
  }

  public Direction getDirection() {
    return direction;
  }

  public Location(int locationX, int locationY, Direction direction) {
    this.locationX = locationX;
    this.locationY = locationY;
    this.direction = direction;
  }
}
