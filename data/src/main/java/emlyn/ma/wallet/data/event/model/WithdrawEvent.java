package emlyn.ma.wallet.data.event.model;

import emlyn.ma.wallet.data.domain.entity.Withdraw;

public record WithdrawEvent(Withdraw oldRecord, Withdraw newRecord) {}
