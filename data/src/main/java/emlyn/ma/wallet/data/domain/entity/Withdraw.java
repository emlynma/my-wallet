package emlyn.ma.wallet.data.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.Jackson3TypeHandler;
import emlyn.ma.wallet.core.contract.ExtraInfo;
import emlyn.ma.wallet.core.error.ErrorCode;
import emlyn.ma.wallet.data.domain.enums.status.WithdrawBizStatus;
import emlyn.ma.wallet.data.domain.enums.status.WithdrawStatus;
import emlyn.ma.wallet.data.domain.enums.type.TradeType;
import emlyn.ma.wallet.data.domain.model.AccountInfo;
import lombok.Data;

import java.util.Date;

@Data
@TableName(value = "withdraw", autoResultMap = true)
public class Withdraw {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String tradeId;
    private String channelId;
    private String outTradeId;
    private String exchangeId;
    private Long userId;

    private Long amount;
    private String currency;
    private TradeType tradeType;

    private WithdrawStatus status;
    private WithdrawBizStatus bizStatus;

    private String errorCode;
    private String errorDesc;

    @TableField(typeHandler = Jackson3TypeHandler.class)
    private AccountInfo payerInfo;
    @TableField(typeHandler = Jackson3TypeHandler.class)
    private AccountInfo payeeInfo;

    @TableField(typeHandler = Jackson3TypeHandler.class)
    private ExtraInfo extraInfo;

    private Date createTime;
    private Date updateTime;
    private Date finishTime;

    private String lockId;
    private Integer version;

    public void setError(ErrorCode errorCode) {
        setErrorCode(errorCode.getCode());
        setErrorDesc(errorCode.getDesc());
    }

    public boolean hasFinished() {
        return WithdrawStatus.checkFinal(status);
    }

    public boolean hasBizFinished() {
        return WithdrawBizStatus.checkFinal(bizStatus);
    }

}
