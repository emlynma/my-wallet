package emlyn.ma.wallet.core.handler;

public interface Handler<Request, Response> {

    Response handle(Request request);

}
