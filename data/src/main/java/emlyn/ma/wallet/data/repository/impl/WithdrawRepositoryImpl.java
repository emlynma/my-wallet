package emlyn.ma.wallet.data.repository.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import emlyn.ma.wallet.core.error.SysErrorCode;
import emlyn.ma.wallet.core.exception.SysException;
import emlyn.ma.wallet.data.domain.entity.Withdraw;
import emlyn.ma.wallet.data.event.EventPublisher;
import emlyn.ma.wallet.data.mapper.WithdrawMapper;
import emlyn.ma.wallet.data.repository.WithdrawRepository;
import emlyn.ma.wallet.data.utility.DataUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.util.Assert;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class WithdrawRepositoryImpl implements WithdrawRepository {

    private final WithdrawMapper withdrawMapper;
    private final EventPublisher eventPublisher;

    private LambdaUpdateWrapper<Withdraw> buildUpdateWrapper(Withdraw condition) {
        Assert.notNull(condition.getTradeId(), "tradeId must not be null");
        Assert.notNull(condition.getVersion(), "version must not be null");
        return new LambdaUpdateWrapper<Withdraw>()
                .eq(Withdraw::getTradeId, condition.getTradeId())
                .eq(Withdraw::getVersion, condition.getVersion())
                ;
    }

    private LambdaQueryWrapper<Withdraw> buildQueryWrapper(Withdraw condition) {
        Assert.isTrue(condition.getTradeId() != null || (condition.getChannelId() != null && condition.getOutTradeId() != null), "query key must not be null");
        return new LambdaQueryWrapper<Withdraw>()
                .eq(condition.getTradeId() != null, Withdraw::getTradeId, condition.getTradeId())
                .eq(condition.getChannelId() != null, Withdraw::getChannelId, condition.getChannelId())
                .eq(condition.getOutTradeId() != null, Withdraw::getOutTradeId, condition.getOutTradeId())
                ;
    }

    @Override
    public void insert(Withdraw entity) {
        int effect = withdrawMapper.insert(entity);
        if (effect != 1) {
            throw new SysException(SysErrorCode.DB_INSERT_ERROR);
        }
        Withdraw record = withdrawMapper.selectOne(buildQueryWrapper(entity));
        DataUtils.copyProperties(record, entity, Withdraw.class);
        eventPublisher.publishEvent(null, entity);
    }

    @Override
    public void delete(Withdraw entity) {
        int effect = withdrawMapper.delete(buildUpdateWrapper(entity));
        if (effect != 1) {
            throw new SysException(SysErrorCode.DB_DELETE_ERROR);
        }
    }

    @Override
    public void update(Withdraw entity, Withdraw update) {
        update.setVersion(DataUtils.newVersion(entity.getVersion()));
        int effect = withdrawMapper.update(update, buildUpdateWrapper(entity));
        if (effect != 1) {
            throw new SysException(SysErrorCode.DB_UPDATE_ERROR);
        }
        Withdraw backup = new Withdraw();
        DataUtils.copyProperties(entity, backup, Withdraw.class);
        DataUtils.copyProperties(update, entity, Withdraw.class);
        eventPublisher.publishEvent(backup, entity);
    }

    @Override
    public List<Withdraw> select(Withdraw condition) {
        return withdrawMapper.selectList(buildQueryWrapper(condition));
    }

    @Override
    public Withdraw selectOne(Withdraw condition) {
        return withdrawMapper.selectOne(buildQueryWrapper(condition));
    }

}
