package swagger.exception;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Optional;

@ControllerAdvice
public class CustomExceptionHandler {

    private static final int OUT_OF_MEMORY_EXIT_CODE = 127;

    @ExceptionHandler(Throwable.class)
    @ResponseBody
    public ErrorResponse handleException(HttpServletResponse response, Throwable throwable) {
        findErrorCause(throwable, OutOfMemoryError.class)
                .ifPresent(this::handleOutOfMemoryError);
        logError("5000", "Internal Server Error", throwable);
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        return new ErrorResponse("5000");
    }

    private void logError(String code, String message, Throwable throwable) {
        System.out.println(code + " : " + message);
        throwable.printStackTrace();
    }

    private <T> Optional<T> findErrorCause(Throwable rootException, Class<T> clazz) {
        Throwable currentException = rootException;
        while (currentException != null) {
            if (clazz.isInstance(currentException)) {
                return Optional.of(clazz.cast(currentException));
            }
            currentException = currentException.getCause();
        }
        return Optional.empty();
    }

    @ExceptionHandler(OutOfMemoryError.class)
    public void handleOutOfMemoryError(OutOfMemoryError error) {
        System.out.println("OutOfMemoryError occurred, stopping application..." + error.getMessage());
        System.exit(OUT_OF_MEMORY_EXIT_CODE);
    }
}
