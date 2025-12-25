package except;
public class WrongString extends WrongObject {
    private String message;
    public WrongString() {
        super();
    }
    public WrongString(String message) {
        super(message);
        this.message = message;
    }
    @Override
    public String getMessage(){
        if (message == "")
        return "Invalid string, try another one";
        return message;
    }
}
//getmessase