import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ElevatorController {
    List<Elevator> elevators;
    Queue<Request> requests;


    public ElevatorController(List<Elevator> elevators){
        this.elevators=elevators;
        this.requests = new LinkedList<>();
    }


    public void dispatchElevator(Request request){
        for(Elevator elevator:elevators){
            if(elevator.state== ElevatorState.STOPPED || elevator.direction==Direction.IDLE){
                elevator.moveToFloor(request.targetFloor);
                elevator.openDoor();
                elevator.closeDoor();
                requests.remove(request);
                break;
            }
        }
    }



}
