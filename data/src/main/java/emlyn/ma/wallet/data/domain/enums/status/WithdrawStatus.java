package emlyn.ma.wallet.data.domain.enums.status;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Getter
@AllArgsConstructor
public enum WithdrawStatus {

    INITIAL(0, "INITIAL"),
    SUCCESS(1, "SUCCESS"),
    REFUSED(2, "REFUSED"),
    ;

    private static final List<WithdrawStatus> FINAL_STATUSES = List.of(SUCCESS, REFUSED);

    private static final Map<WithdrawStatus, Set<WithdrawStatus>> STATUS_MACHINE = Map.of(
            INITIAL, Set.of(SUCCESS, REFUSED)
    );

    @EnumValue
    @JsonValue
    private final Integer code;
    private final String  desc;

    public static boolean checkFinal(WithdrawStatus status) {
        return FINAL_STATUSES.contains(status);
    }

    public static boolean checkReachability(WithdrawStatus from, WithdrawStatus to) {
        return STATUS_MACHINE.getOrDefault(from, Collections.emptySet()).contains(to);
    }

}
