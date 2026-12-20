package emlyn.ma.wallet.data.event.model;

import emlyn.ma.wallet.data.domain.entity.Recharge;

public record RechargeEvent(Recharge oldRecord, Recharge newRecord) {}
