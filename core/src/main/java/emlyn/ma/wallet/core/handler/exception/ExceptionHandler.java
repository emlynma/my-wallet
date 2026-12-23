package emlyn.ma.wallet.core.handler.exception;

import emlyn.ma.wallet.core.handler.annotation.HandlerType;
import org.springframework.aop.support.AopUtils;
import org.springframework.core.ResolvableType;

public interface ExceptionHandler<Exception extends RuntimeException, Response> {

    Response handle(Exception exception);

    default Class<?> getHandlerType() {
        Class<?> exceptionHandlerType = AopUtils.getTargetClass(this);
        HandlerType annotation = exceptionHandlerType.getAnnotation(HandlerType.class);
        return annotation == null ? null : annotation.value();
    }

    default Class<?> getExceptionType() {
        Class<?> exceptionHandlerType = AopUtils.getTargetClass(this);
        ResolvableType resolvableType = ResolvableType.forClass(exceptionHandlerType).as(ExceptionHandler.class);
        return resolvableType.getGeneric(0).resolve();
    }

}
