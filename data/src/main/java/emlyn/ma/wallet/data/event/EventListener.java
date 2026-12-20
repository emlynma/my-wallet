package emlyn.ma.wallet.data.event;

import emlyn.ma.wallet.core.utility.JsonUtils;
import emlyn.ma.wallet.data.event.model.ExchangeEvent;
import emlyn.ma.wallet.data.event.model.RechargeEvent;
import emlyn.ma.wallet.data.event.model.WithdrawEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Slf4j
@Component
public class EventListener {

    @TransactionalEventListener(fallbackExecution = true)
    public void onExchangeEvent(ExchangeEvent event) {
        log.info("Received Exchange Event: {}", JsonUtils.toJson(event));
    }

    @TransactionalEventListener(fallbackExecution = true)
    public void onRechargeEvent(RechargeEvent event) {
        log.info("Received Recharge Event: {}", JsonUtils.toJson(event));
    }

    @TransactionalEventListener(fallbackExecution = true)
    public void onWithdrawEvent(WithdrawEvent event) {
        log.info("Received Withdraw Event: {}", JsonUtils.toJson(event));
    }

}
