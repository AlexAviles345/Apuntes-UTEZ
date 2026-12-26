package utez.edu.mx.API_AnimalesBD.utils.configExceptions;

public class ErrorResponse {

    private int status;
    private String message;
    private String reason;

    public ErrorResponse(int status,String message, String reason) {
        this.status = status;
        this.message = message;
        this.reason = reason;
    }

    // Getters y setters
    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
