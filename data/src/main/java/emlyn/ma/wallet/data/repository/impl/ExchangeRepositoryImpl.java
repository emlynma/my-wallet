package emlyn.ma.wallet.data.repository.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import emlyn.ma.wallet.core.error.SysErrorCode;
import emlyn.ma.wallet.core.exception.SysException;
import emlyn.ma.wallet.data.domain.entity.Exchange;
import emlyn.ma.wallet.data.event.EventPublisher;
import emlyn.ma.wallet.data.mapper.ExchangeMapper;
import emlyn.ma.wallet.data.repository.ExchangeRepository;
import emlyn.ma.wallet.data.utility.DataUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.util.Assert;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ExchangeRepositoryImpl implements ExchangeRepository {

    private final ExchangeMapper exchangeMapper;
    private final EventPublisher eventPublisher;

    private LambdaUpdateWrapper<Exchange> buildUpdateWrapper(Exchange condition) {
        Assert.isTrue(condition.getExchangeId() != null, "exchangeId must not be null");
        Assert.isTrue(condition.getVersion() != null, "version must not be null");
        return new LambdaUpdateWrapper<Exchange>()
                .eq(Exchange::getExchangeId, condition.getExchangeId())
                .eq(Exchange::getVersion, condition.getVersion())
                ;
    }

    private LambdaQueryWrapper<Exchange> buildQueryWrapper(Exchange condition) {
        Assert.isTrue(condition.getExchangeId() != null || condition.getTradeId() != null, "query key must not be null");
        return new LambdaQueryWrapper<Exchange>()
                .eq(condition.getTradeId() != null, Exchange::getTradeId, condition.getTradeId())
                .eq(condition.getExchangeId() != null, Exchange::getExchangeId, condition.getExchangeId())
                ;
    }

    @Override
    public void insert(Exchange entity) {
        int effect = exchangeMapper.insert(entity);
        if (effect != 1) {
            throw new SysException(SysErrorCode.DB_INSERT_ERROR);
        }
        Exchange record = exchangeMapper.selectOne(buildQueryWrapper(entity));
        DataUtils.copyProperties(record, entity, Exchange.class);
        eventPublisher.publishEvent(null, entity);
    }

    @Override
    public void delete(Exchange entity) {
        int effect = exchangeMapper.delete(buildUpdateWrapper(entity));
        if (effect != 1) {
            throw new SysException(SysErrorCode.DB_DELETE_ERROR);
        }
    }

    @Override
    public void update(Exchange entity, Exchange update) {
        update.setVersion(DataUtils.newVersion(entity.getVersion()));
        int effect = exchangeMapper.update(update, buildUpdateWrapper(entity));
        if (effect != 1) {
            throw new SysException(SysErrorCode.DB_UPDATE_ERROR);
        }
        Exchange backup = new Exchange();
        DataUtils.copyProperties(entity, backup, Exchange.class);
        DataUtils.copyProperties(update, entity, Exchange.class);
        eventPublisher.publishEvent(backup, entity);
    }

    @Override
    public List<Exchange> select(Exchange condition) {
        return exchangeMapper.selectList(buildQueryWrapper(condition));
    }

    @Override
    public Exchange selectOne(Exchange condition) {
        return exchangeMapper.selectOne(buildQueryWrapper(condition));
    }

}
