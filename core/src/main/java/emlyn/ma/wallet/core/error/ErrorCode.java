package emlyn.ma.wallet.core.error;

public interface ErrorCode {

    String getCode();

    String getDesc();

    default String display() {
        return getDesc() + "(" + getCode() + ")";
    }

}
