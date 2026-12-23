package emlyn.ma.wallet.core.handler.exception;

import emlyn.ma.wallet.core.handler.Handler;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class ExceptionHandlerFactory {

    private final List<ExceptionHandler<?, ?>> exceptionHandlerList;

    private final Map<Class<?>, Map<Class<?>, ExceptionHandler<?, ?>>> exceptionHandlerMap = new HashMap<>();

    @PostConstruct
    private void register() {
        for (var exceptionHandler : exceptionHandlerList) {
            Class<?> bizHandlerType = exceptionHandler.getHandlerType();
            Class<?> exceptionType  = exceptionHandler.getExceptionType();
            exceptionHandlerMap.computeIfAbsent(bizHandlerType, k -> new HashMap<>()).put(exceptionType, exceptionHandler);
        }
    }

    private ExceptionHandler<?, ?> getHandler(Class<?> handlerType, Class<?> exceptionType) {
        return exceptionHandlerMap.getOrDefault(handlerType, Map.of()).get(exceptionType);
    }

    @SuppressWarnings("unchecked")
    public <T> T handle(Handler<?, ?> handler, RuntimeException exception) {
        var exceptionHandler = (ExceptionHandler<RuntimeException, ?>) getHandler(handler.getClass(), exception.getClass());
        if (exceptionHandler != null) {
            return (T) exceptionHandler.handle(exception);
        }
        throw exception;
    }

}
