package emlyn.ma.wallet.data.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.Jackson3TypeHandler;
import emlyn.ma.wallet.core.contract.ExtraInfo;
import emlyn.ma.wallet.core.error.ErrorCode;
import emlyn.ma.wallet.data.domain.enums.status.ExchangeStatus;
import emlyn.ma.wallet.data.domain.enums.type.ExchangeType;
import emlyn.ma.wallet.data.domain.enums.type.TradeType;
import emlyn.ma.wallet.data.domain.model.FundNode;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@TableName(value = "exchange", autoResultMap = true)
public class Exchange {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String tradeId;
    private String exchangeId;
    private Long userId;

    private Long amount;
    private String currency;
    private TradeType tradeType;
    private ExchangeType exchangeType;

    private ExchangeStatus status;

    private String errorCode;
    private String errorDesc;

    @TableField(typeHandler = Jackson3TypeHandler.class)
    private List<FundNode> baseNodes;
    @TableField(typeHandler = Jackson3TypeHandler.class)
    private List<FundNode> oppoNodes;

    private String changeReq;
    private String changeRes;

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
        return ExchangeStatus.checkFinal(status);
    }

}
