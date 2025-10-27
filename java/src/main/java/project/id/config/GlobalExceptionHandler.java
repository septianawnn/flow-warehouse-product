package project.id.config;

import org.apache.http.protocol.HTTP;
import org.hibernate.dialect.lock.OptimisticEntityLockException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import project.id.util.ApiResponse;

import javax.persistence.OptimisticLockException;


/**
 * @author pi
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> handleIllegalArgument(IllegalArgumentException ex) {
        return new ResponseEntity<>(new ApiResponse<>("422", "Failed", ex.getMessage()), HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler(OptimisticLockException.class)
    public ResponseEntity<?> handleOptimisticLock (OptimisticLockException ex) {
        return new ResponseEntity<>(new ApiResponse<>("409", "Failed", ex.getMessage()), HttpStatus.CONFLICT);
    }
}
