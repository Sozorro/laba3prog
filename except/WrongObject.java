package except;

public class WrongObject extends RuntimeException {
    private String message;
    public WrongObject() {
        super();
    }
    public WrongObject(String message) {
        super(message);
        this.message = message;
    }
    @Override
    public String getMessage(){
        if (message == "")
        return "Invalid type or a null value is set";
        return message;
    }
}
