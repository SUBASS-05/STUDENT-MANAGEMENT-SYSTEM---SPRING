package org.example.student_management;

import java.time.LocalDateTime;
import java.util.List;

public class ErrorResponse {
    private Integer status;
    private List<String> message;
    private LocalDateTime timestamp;

    public ErrorResponse(Integer status, List<String> message){
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public Integer getStatus(){
        return status;
    }

    public List<String> getMessage(){
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
