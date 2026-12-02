import stanford.karel.*;

public class MyKarel extends Karel {

    public void run() {
        doubleMoveKarel();
        turnLeft();
        move();
        pickBeeper();
        tripleMoveKarel();
        turnLeft();
        doubleMoveKarel();
        putBeeper();
        turnLeft();
        move();
        turnLeft();
        move();
        putBeeper();
        doubleTheBeepers();
        turnLeft();
        move();
        putBeeper();
        turnLeft();
        move();
        putBeeper();
        turnAround();
        move();
        putBeeper();
        doubleTheBeepers();
        turnLeft();
        move();
        turnLeft();
        doubleMoveKarel();
        putBeeper();
        turnLeft();
        quadrupleMoveKarel();
        pickBeeper();
        turnLeft();
        quadrupleMoveKarel();
        turnLeft();
        doubleMoveKarel();
        putBeeper();
        turnLeft();
        doubleTheBeepers();
        move();
        turnLeft();
        move();
        turnLeft();
        move();
        putBeeper();
        doubleTheBeepers();
        turnLeft();
        move();
        putBeeper();
        move();
        turnLeft();
        move();
        putBeeper();
        doubleTheBeepers();
        turn180();
        doubleMoveKarel();
        putBeeper();
        doubleMoveKarel();
        turnLeft();
        tripleMoveKarel();
        turnLeft();
        doubleMoveKarel();
        putBeeper();
        putBeeper();
        doubleMoveKarel();
        putBeeper();
        turnLeft();
        quadrupleMoveKarel();
        putBeeper();
        turnLeft();
        quadrupleMoveKarel();
        putBeeper();
        turn180();
        quadrupleMoveKarel();
        turnAround();
        doubleMoveKarel();
        turnAround();

    }

    public void doubleTheBeepers() {
        putDoubleBeeperOnNextDoor();
//        moveBeeperOnNextDoorBack();
    }

    private void putDoubleBeeperOnNextDoor() {
        while (beepersPresent()) {
            putBeeper();
            turnAround();
            move();

        }
    }

    private void doubleMoveKarel() {
        move();
        move();
    }

    private void tripleMoveKarel() {
        move();
        move();
        move();
    }

    private void quadrupleMoveKarel() {
        move();
        move();
        move();
        move();
    }

    private void turn180() {
        turnLeft();
        turnLeft();
    }

    private void turnAround() {
        turnLeft();
        turnLeft();
        turnLeft();
    }
}