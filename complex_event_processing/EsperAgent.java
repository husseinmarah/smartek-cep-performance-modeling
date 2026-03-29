package esper.events;

import esper.pojo.Battery;
import esper.pojo.Position;
import esper.pojo.Task;

import java.io.Serializable;
import java.time.Instant;

public class RobotEvent implements Serializable {
  String robotId;
  String eventId;
  String robotLabel;
  String robotTag;
  long timeStamp;
  Position position;
  Position origin;
  Position destination;
  Battery battery;
  Task movementTask;
  long velocity;
  Instant dateTimeStamp;
  long angle;

  public RobotEvent(String robotId, String eventId, String robotLabel, String robotTag, Position position, Position origin, Position destination, Battery battery, Task task, long velocity, long angle, long timeStamp, Instant dateTimeStamp) {
    this.robotId = robotId;
    this.eventId = eventId;
    this.robotLabel = robotLabel;
    this.robotTag = robotTag;
    this.position = position;
    this.origin = origin;
    this.destination = destination;
    this.battery = battery;
    this.movementTask = task;
    this.velocity = velocity;
    this.angle = angle;
    this.timeStamp = timeStamp;
    this.dateTimeStamp = dateTimeStamp;
  }

  public String getRobotTag() {
    return robotTag;
  }

  public void setRobotTag(String robotTag) {
    this.robotTag = robotTag;
  }

  public String getRobotLabel() {
    return robotLabel;
  }

  public RobotEvent() {}

  public RobotEvent(String robotId) {
    this.robotId = robotId;
  }

  public RobotEvent(String robotId, Position position) {
    this.robotId = robotId;
    this.position = position;
  }

  public RobotEvent(String robotId, Task task) {
    this.robotId = robotId;
    this.movementTask = task;
  }

  public RobotEvent(String robotId, Position position, Position destination) {
    this.robotId = robotId;
    this.position = position;
    this.destination = destination;
  }

  public RobotEvent(String robotId, long velocity) {
    this.robotId = robotId;
    this.velocity = velocity;
  }

  public void setRobotLabel(String robotLabel) {
    this.robotLabel = robotLabel;
  }

  public String getEventId() {
    return eventId;
  }

  public void setEventId(String eventId) {
    this.eventId = eventId;
  }

  // Getters and setters are essential to retrieve the variable using Esper engine
  public String getRobotId() {
    return robotId;
  }

  public void setRobotId(String robotId) {
    this.robotId = robotId;
  }

  public long getVelocity() {
    return velocity;
  }

  public void setVelocity(long velocity) {
    this.velocity = velocity;
  }

  public Position getPosition() {
    return position;
  }

  public void setPosition(Position position) {
    this.position = position;
  }

  public Position getDestination() {
    return destination;
  }

  public void setDestination(Position destination) {
    this.destination = destination;
  }

  public Battery getBattery() {
    return battery;
  }

  public void setBattery(Battery battery) {
    this.battery = battery;
  }

  public Task getMovementTask() {
    return movementTask;
  }

  public void setMovementTask(Task movementTask) {
    this.movementTask = movementTask;
  }

  public long getTimeStamp() {
    return timeStamp;
  }

  public void setTimeStamp(long timeStamp) {
    this.timeStamp = timeStamp;
  }

  public long getAngle() {
    /*// This returns the angle as 2π (0-360)
    if (angle < 0) {
        angle += 360;
    }*/
    return angle;
  }

  public void setAngle(long angle) {
    this.angle = angle;
  }

  public Instant getDateTimeStamp() {
    setDateTimeStamp();
    return dateTimeStamp;
  }

  public void setDateTimeStamp() {
    //this.dateTime = dateTime;
    // Convert to Instant (UTC)
    this.dateTimeStamp = Instant.ofEpochMilli(getTimeStamp());
  }

  public Position getOrigin() {
    return origin;
  }

  public void setOrigin(Position origin) {
    this.origin = origin;
  }

  @Override
  public String toString() {
    return "RobotEvent{" +
      "robotId='" + robotId + '\'' +
      ", eventId='" + eventId + '\'' +
      ", robotLabel='" + robotLabel + '\'' +
      ", robotTag='" + robotTag + '\'' +
      ", timeStamp=" + timeStamp +
      ", origin=" + origin +
      ", destination=" + destination +
      ", position=" + position +
      ", battery=" + battery +
      ", movementTask=" + movementTask +
      ", velocity=" + velocity +
      ", dateTimeStamp=" + dateTimeStamp +
      ", angle=" + angle +
      '}';
  }
}