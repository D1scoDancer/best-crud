package ru.d1scodancer.best_crud.exception;

import java.time.OffsetDateTime;

public class ApiError {
    public String traceId;
    public int status;
    public String error;
    public String errorCode;
    public String message;
    public String path;
    public OffsetDateTime timestamp;

    public static ApiError of(String traceId, int status, String error,
                              String errorCode, String message, String path,
                              OffsetDateTime timestamp) {
        ApiError e = new ApiError();
        e.traceId = traceId;
        e.status = status;
        e.error = error;
        e.errorCode = errorCode;
        e.message = message;
        e.path = path;
        e.timestamp = timestamp;
        return e;
    }
}
