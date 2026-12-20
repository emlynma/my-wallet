package emlyn.ma.wallet.data.repository.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import emlyn.ma.wallet.core.error.SysErrorCode;
import emlyn.ma.wallet.core.exception.SysException;
import emlyn.ma.wallet.data.domain.entity.Recharge;
import emlyn.ma.wallet.data.event.EventPublisher;
import emlyn.ma.wallet.data.mapper.RechargeMapper;
import emlyn.ma.wallet.data.repository.RechargeRepository;
import emlyn.ma.wallet.data.utility.DataUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.util.Assert;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class RechargeRepositoryImpl implements RechargeRepository {

    private final RechargeMapper rechargeMapper;
    private final EventPublisher eventPublisher;

    private LambdaUpdateWrapper<Recharge> buildUpdateWrapper(Recharge condition) {
        Assert.notNull(condition.getTradeId(), "tradeId must not be null");
        Assert.notNull(condition.getVersion(), "version must not be null");
        return new LambdaUpdateWrapper<Recharge>()
                .eq(Recharge::getTradeId, condition.getTradeId())
                .eq(Recharge::getVersion, condition.getVersion())
                ;
    }

    private LambdaQueryWrapper<Recharge> buildQueryWrapper(Recharge condition) {
        Assert.isTrue(condition.getTradeId() != null || (condition.getChannelId() != null && condition.getOutTradeId() != null), "query key must not be null");
        return new LambdaQueryWrapper<Recharge>()
                .eq(condition.getTradeId() != null, Recharge::getTradeId, condition.getTradeId())
                .eq(condition.getChannelId() != null, Recharge::getChannelId, condition.getChannelId())
                .eq(condition.getOutTradeId() != null, Recharge::getOutTradeId, condition.getOutTradeId())
                ;
    }

    @Override
    public void insert(Recharge entity) {
        int effect = rechargeMapper.insert(entity);
        if (effect != 1) {
            throw new SysException(SysErrorCode.DB_INSERT_ERROR);
        }
        Recharge record = rechargeMapper.selectOne(buildQueryWrapper(entity));
        DataUtils.copyProperties(record, entity, Recharge.class);
        eventPublisher.publishEvent(null, entity);
    }

    @Override
    public void delete(Recharge entity) {
        int effect = rechargeMapper.delete(buildUpdateWrapper(entity));
        if (effect != 1) {
            throw new SysException(SysErrorCode.DB_DELETE_ERROR);
        }
    }

    @Override
    public void update(Recharge entity, Recharge update) {
        update.setVersion(DataUtils.newVersion(entity.getVersion()));
        int effect = rechargeMapper.update(update, buildUpdateWrapper(entity));
        if (effect != 1) {
            throw new SysException(SysErrorCode.DB_UPDATE_ERROR);
        }
        Recharge backup = new Recharge();
        DataUtils.copyProperties(entity, backup, Recharge.class);
        DataUtils.copyProperties(update, entity, Recharge.class);
        eventPublisher.publishEvent(backup, entity);
    }

    @Override
    public List<Recharge> select(Recharge condition) {
        return rechargeMapper.selectList(buildQueryWrapper(condition));
    }

    @Override
    public Recharge selectOne(Recharge condition) {
        return rechargeMapper.selectOne(buildQueryWrapper(condition));
    }

}
