package emlyn.ma.wallet.core.handler.annotation;

import emlyn.ma.wallet.core.handler.Handler;
import org.springframework.stereotype.Component;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Component
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface HandlerType {

    Class<? extends Handler<?,?>> value();

}
