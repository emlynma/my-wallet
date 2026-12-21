package emlyn.ma.wallet.data.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import emlyn.ma.wallet.data.common.lock.LockExecutor;
import emlyn.ma.wallet.data.common.lock.LockSQL;
import emlyn.ma.wallet.data.domain.entity.Withdraw;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

public interface WithdrawMapper extends BaseMapper<Withdraw>, LockExecutor {

    @Override
    @Update(LockSQL.WITHDRAW_LOCKED_SQL)
    int locked(@Param("key") String key, @Param("val") String val, @Param("expire") int expire);

    @Override
    @Update(LockSQL.WITHDRAW_UNLOCK_SQL)
    int unlock(@Param("key") String key, @Param("val") String val);

}
