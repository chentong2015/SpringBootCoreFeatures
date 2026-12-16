package swagger.transformer;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import swagger.model.ErrorResponse;

@ControllerAdvice
public class CustomExceptionHandler {

    // 处理静态资源不存在的情况, NOT_FOUND应该返回404
    @ExceptionHandler(NoResourceFoundException.class)
    @ResponseBody
    public ResponseEntity<Void> handleNoResourceFound(NoResourceFoundException exception) {
        if ("swagger-ui/swagger-ui.css.map".equals(exception.getResourcePath())) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(Throwable.class)
    @ResponseBody
    public ErrorResponse handleException(HttpServletResponse response, Throwable throwable) {
        logError("5000", "Internal Server Error", throwable);
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        return new ErrorResponse("5000");
    }

    private void logError(String code, String message, Throwable throwable) {
        System.out.println(code + " : " + message);
        throwable.printStackTrace();
    }
}
