package emlyn.ma.wallet.core.error;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SysErrorCode implements ErrorCode {

    SUCCESS("200", "success"),
    UNKNOWN("500", "unknown"),

    PARAM_ILLEGAL("40001", "param illegal"),

    FAILURE("50001", "system failure"),
    WARNING("50002", "system warning"),

    RPC_FAILURE("50011", "rpc failure"),
    RPC_TIMEOUT("50012", "rpc timeout"),

    DB_INSERT_ERROR("50021", "database insert error"),
    DB_UPDATE_ERROR("50022", "database update error"),
    DB_DELETE_ERROR("50023", "database delete error"),
    DB_SELECT_ERROR("50024", "database select error"),
    DB_LOCKED_ERROR("50025", "database locked error"),
    DB_UNLOCK_ERROR("50026", "database unlock error"),

    REDIS_GET_ERROR("50031", "redis get error"),
    REDIS_SET_ERROR("50032", "redis set error"),
    REDIS_EXE_ERROR("50033", "redis exe error"),

    MESSAGE_PRODUCE("50041", "message produce error"),
    MESSAGE_CONSUME("50042", "message consume error"),
    ;

    private final String code;
    private final String desc;

    @Override
    public String toString() {
        return display();
    }

}
