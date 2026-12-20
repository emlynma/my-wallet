package emlyn.ma.wallet.data.utility;

import lombok.SneakyThrows;
import lombok.experimental.UtilityClass;
import org.springframework.util.Assert;

import java.lang.reflect.Field;

@UtilityClass
public class DataUtils {

    @SneakyThrows
    public static void copyProperties(Object source, Object target, Class<?> type) {
        if (!type.isInstance(source) || !type.isInstance(target)) {
            throw new ClassCastException();
        }
        Field[] fields = source.getClass().getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true);
            Object value = field.get(source);
            if (value != null) {
                field.set(target, value);
            }
        }
    }

    @SneakyThrows
    public int newVersion(Integer version) {
        Assert.notNull(version, "version must not be null");
        return version + 1;
    }

}
