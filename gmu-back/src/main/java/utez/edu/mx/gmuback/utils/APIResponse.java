package utez.edu.mx.gmuback.utils;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
@Getter
@Setter
public class APIResponse {
    private String message;
    private Object data;
    private boolean error;
    private HttpStatus status;

    public APIResponse(String message, HttpStatus status) {
        this.message = message;
        this.status = status;
    }

    public APIResponse(String message, Object data, HttpStatus status) {
        this.message = message;
        this.data = data;
        this.status = status;
    }

    public APIResponse(String message, HttpStatus status, boolean error) {
        this.message = message;
        this.status = status;
        this.error = error;
    }
}