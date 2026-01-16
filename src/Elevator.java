public class Elevator {
    int id;
    int currentFloor;
    Direction direction;
    ElevatorState state;
    int capacity;
    int currentLoad;


    public Elevator(int id,int capacity){
        this.id=id;
        this.capacity=capacity;
        this.currentFloor=0;
        this.direction=Direction.IDLE;
        this.state =ElevatorState.STOPPED;
        this.currentLoad=0;
    }

    public void moveToFloor(int floor){
        if(floor>currentFloor) direction = Direction.UP;
        else if(floor<currentFloor)direction=Direction.DOWN;
        else direction = Direction.IDLE;
    }

    public void openDoor(){
        state =ElevatorState.DOOR_OPEN;
        System.out.println("elevator"+ id + " doors opened at floor"+currentFloor);
    }

    public  void closeDoor(){
        state=ElevatorState.STOPPED;
        System.out.println("evelator"+ id +" doors closed at floor"+ currentFloor);
    }
}
