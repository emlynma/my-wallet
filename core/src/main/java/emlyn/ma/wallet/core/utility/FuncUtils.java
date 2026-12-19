package emlyn.ma.wallet.core.utility;

import emlyn.ma.wallet.core.error.SysErrorCode;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.Callable;
import java.util.function.Function;

@Slf4j
@UtilityClass
public class FuncUtils {

    public void runQuietly(Runnable runnable) {
        try {
            runnable.run();
        } catch (Exception e) {
            log.warn("{}", SysErrorCode.WARNING, e);
        }
    }

    public <T> T callQuietly(Callable<T> callable) {
        try {
            return callable.call();
        } catch (Exception e) {
            log.warn("{}", SysErrorCode.WARNING, e);
            return null;
        }
    }

    public <T, R> R getValue(T object, Function<T, R> getter) {
        if (object == null) {
            return null;
        }
        return getter.apply(object);
    }

}
