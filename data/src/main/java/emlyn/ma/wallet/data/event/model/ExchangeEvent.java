package emlyn.ma.wallet.data.event.model;

import emlyn.ma.wallet.data.domain.entity.Exchange;

public record ExchangeEvent(Exchange oldRecord, Exchange newRecord) {}