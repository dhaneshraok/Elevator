public class Request {

    int targetFloor;
    Direction direction;

    public Request(int targetFloor){
        this.targetFloor = targetFloor;
    }

    public Request(int targetFloor,Direction direction){
        this.targetFloor=targetFloor;
        this.direction=direction;
    }
}
