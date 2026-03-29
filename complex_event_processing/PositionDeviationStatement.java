package esper.statements;

import esper.subscribers.StatementSubscriber;

public class PositionDeviationStatement implements StatementSubscriber {
    String statementName;
    String eventName;
    int statementID;

    public PositionDeviationStatement(int statementID, String statementName, String eventName) {
        this.statementID = statementID; // the id of the statement
        this.statementName = statementName; // the name and the description of the EPL statement
        this.eventName = eventName; // the name of the target event
    }

    /**
     * {@inheritDoc}
     */
    public String getStatement() {
        return String.format("""
                @name('%s')
                select * from RobotEvent
                match_recognize (
                    partition by robotId
                    measures
                        A.robotId as robotId,
                        A.origin as origin,
                        A.destination as destination,
                        A.position as first_position,
                        B[0].position as middle1_position,
                        C[0].position as middle2_position,
                        D.position as current_position,
                        MathUtils.distance(A.position, D.position) as distance_traveled,
                        MathUtils.deviation(A.origin, A.destination, A.position) as deviation1,
                        MathUtils.deviation(A.origin, A.destination, B[0].position) as deviation2,
                        MathUtils.deviation(A.origin, A.destination, C[0].position) as deviation3,
                        MathUtils.deviation(A.origin, A.destination, D.position) as deviation4,
                        (D.timeStamp - A.timeStamp) as time_difference
                    pattern (A B+? C+? D)
                    interval 20 seconds
                    define
                        A as MathUtils.deviation(A.origin, A.destination, A.position) >= 100,
                        B as MathUtils.deviation(A.origin, A.destination, B.position) >= 150,
                        C as MathUtils.deviation(A.origin, A.destination, C.position) >= 200,
                        D as (MathUtils.equal(A.origin, D.origin) and MathUtils.equal(A.destination, D.destination) and MathUtils.deviation(A.origin, A.destination, D.position) >= 200) and (D.timeStamp - A.timeStamp) <= 15000 and (D.timeStamp - A.timeStamp) >=5000)
                """, statementName, eventName);

    }
}