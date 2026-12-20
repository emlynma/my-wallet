package emlyn.ma.wallet.core.contract;

import java.util.HashMap;

public class ExtraInfo extends HashMap<String, Object> {

    public String getString(String key) {
        Object value = this.get(key);
        if (value instanceof String) {
            return (String) value;
        }
        return null;
    }

    public Integer getInteger(String key) {
        Object value = this.get(key);
        if (value instanceof Integer) {
            return (Integer) value;
        }
        return null;
    }

    public Long getLong(String key) {
        Object value = this.get(key);
        if (value instanceof Integer) {
            return Long.valueOf((Integer) value);
        }
        if (value instanceof Long) {
            return (Long) value;
        }
        return null;
    }

    public Boolean getBoolean(String key) {
        Object value = this.get(key);
        if (value instanceof Boolean) {
            return (Boolean) value;
        }
        return null;
    }

}
