package emlyn.ma.wallet.core.contract;

import emlyn.ma.wallet.core.error.ErrorCode;
import emlyn.ma.wallet.core.error.SysErrorCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {

    private String code;
    private String desc;
    private T      data;

    public ApiResponse(ErrorCode errorCode, T data) {
        this.code = errorCode.getCode();
        this.desc = errorCode.getDesc();
        this.data = data;
    }

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(SysErrorCode.SUCCESS, data);
    }

    public static <T> ApiResponse<T> failure(ErrorCode errorCode) {
        return new ApiResponse<>(errorCode, null);
    }

    public boolean successful() {
        return SysErrorCode.SUCCESS.getCode().equals(this.code);
    }

}
