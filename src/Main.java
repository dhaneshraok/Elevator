import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Elevator elevator1 = new Elevator(1,5);
        Elevator elevator2 = new Elevator(2,5);


        List<Elevator> elevators = new ArrayList<>();
        elevators.add(elevator1);
        elevators.add(elevator2);

        ElevatorController elevatorController = new ElevatorController(elevators);


        System.out.println("Person presses UP button on floor 3.");
        Request request = new Request(3, Direction.UP);

        elevatorController.dispatchElevator(request);
    }
}