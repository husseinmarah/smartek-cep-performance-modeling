package esper.statements;

import esper.subscribers.StatementSubscriber;

public class CollisionDetectionStatementX implements StatementSubscriber {
  private static int THETA_THRESHOLD = 40;
  private static int TIME_WINDOW = 3000;
  String statementName;
  String eventName;
  int statementID;

  public CollisionDetectionStatementX(int statementID, String statementName, String eventName) {
    this.statementID = statementID; // the id of the statement
    this.statementName = statementName; // the name and the description of the EPL statement
    this.eventName = eventName; // the name of the target event
  }

  /**
   * {@inheritDoc}
   */
  public String getStatement() {
    /*This statement detects two robots drives towards the same vertex*/
    // Find robots that are going to the same vertex and have less than 3000 cm distance
    return String.format(
      ""
      "
      @name('%s') SELECT r1.robotId AS robot1Id,
      r2.robotId AS robot2Id,
      r1.movementTask.toVertex AS toVertex,
      r1.movementTask.fromVertex AS fromVertex1,
      r2.movementTask.fromVertex AS fromVertex2,
      Math.sqrt(
        Math.pow(r1.position.x - r2.position.x, 2) +
        Math.pow(r1.position.y - r2.position.y, 2)
      ) AS distance FROM pattern[
        every r1 = RobotEvent(movementTask.toVertex IS NOT NULL) -
        > r2 = RobotEvent(movementTask.toVertex = r1.movementTask.toVertex AND r1.robotId < > r2.robotId AND r1.movementTask.fromVertex < > r2.movementTask.fromVertex)
      ] HAVING Math.sqrt(
        Math.pow(r1.position.x - r2.position.x, 2) +
        Math.pow(r1.position.y - r2.position.y, 2)
      ) < TIME_WINDOW

      ""
      ", statementName, eventName);

    }
  }