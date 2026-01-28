package exception;

public class StudentDoesntExist extends RuntimeException {
    String msg;

    public StudentDoesntExist(String msg) {
        this.msg = msg;
    }

    @Override
    public String toString() {
        return "StudentDoesntExist{" +
                "msg='" + msg + '\'' +
                '}';
    }
}
