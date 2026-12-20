package emlyn.ma.wallet.data.event;

import emlyn.ma.wallet.data.domain.entity.Exchange;
import emlyn.ma.wallet.data.domain.entity.Recharge;
import emlyn.ma.wallet.data.domain.entity.Withdraw;
import emlyn.ma.wallet.data.event.model.ExchangeEvent;
import emlyn.ma.wallet.data.event.model.RechargeEvent;
import emlyn.ma.wallet.data.event.model.WithdrawEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EventPublisher {

    private final ApplicationEventPublisher applicationEventPublisher;

    public void publishEvent(Exchange oldRecord, Exchange newRecord) {
        applicationEventPublisher.publishEvent(new ExchangeEvent(oldRecord, newRecord));
    }

    public void publishEvent(Recharge oldRecord, Recharge newRecord) {
        applicationEventPublisher.publishEvent(new RechargeEvent(oldRecord, newRecord));
    }

    public void publishEvent(Withdraw oldRecord, Withdraw newRecord) {
        applicationEventPublisher.publishEvent(new WithdrawEvent(oldRecord, newRecord));
    }

}
