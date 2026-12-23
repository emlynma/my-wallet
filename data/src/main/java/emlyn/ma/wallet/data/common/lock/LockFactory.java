package emlyn.ma.wallet.data.common.lock;

import emlyn.ma.wallet.core.handler.lock.Lock;
import emlyn.ma.wallet.data.mapper.ExchangeMapper;
import emlyn.ma.wallet.data.mapper.RechargeMapper;
import emlyn.ma.wallet.data.mapper.WithdrawMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class LockFactory {

    private static final int DEFAULT_EXPIRE = 10 * 1000; // 10s

    private final RechargeMapper rechargeMapper;
    private final WithdrawMapper withdrawMapper;
    private final ExchangeMapper exchangeMapper;

    public Lock createRechargeLock(String tradeId) {
        return new LockImpl(rechargeMapper, tradeId, UUID.randomUUID().toString(), DEFAULT_EXPIRE);
    }

    public Lock createWithdrawLock(String tradeId) {
        return new LockImpl(withdrawMapper, tradeId, UUID.randomUUID().toString(), DEFAULT_EXPIRE);
    }

    public Lock createExchangeLock(String exchangeId) {
        return new LockImpl(exchangeMapper, exchangeId, UUID.randomUUID().toString(), DEFAULT_EXPIRE);
    }

}
