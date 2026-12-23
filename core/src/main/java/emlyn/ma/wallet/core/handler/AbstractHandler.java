package emlyn.ma.wallet.core.handler;

import emlyn.ma.wallet.core.handler.exception.ExceptionHandlerFactory;
import emlyn.ma.wallet.core.handler.lock.Lock;
import org.springframework.beans.factory.annotation.Autowired;

public abstract class AbstractHandler<Request, Response> implements Handler<Request, Response> {

    @Autowired
    private ExceptionHandlerFactory factory;

    private final ThreadLocal<Lock> lockHolder = new ThreadLocal<>();

    @Override
    public Response handle(Request request) {
        try {

            return doHandle(request);

        } catch (RuntimeException e) {

            return factory.handle(this, e);

        } finally {
            unlock();
        }
    }

    protected abstract Response doHandle(Request request);

    public void locked(Lock lock) {
        lock.locked();
        lockHolder.set(lock);
    }

    public void unlock() {
        Lock lock = lockHolder.get();
        if (lock == null) {
            return;
        }
        lockHolder.remove();
        lock.unlock();
    }

}
