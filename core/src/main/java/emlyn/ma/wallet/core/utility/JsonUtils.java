package emlyn.ma.wallet.core.utility;

import lombok.SneakyThrows;
import lombok.experimental.UtilityClass;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;

@UtilityClass
public class JsonUtils {

    private static final JsonMapper JSON_MAPPER = JsonMapper.builder()
            .findAndAddModules()
            .build();

    @SneakyThrows
    public static String toJson(Object object) {
        return JSON_MAPPER.writeValueAsString(object);
    }

    @SneakyThrows
    public static <T> T toObject(String json, Class<T> type) {
        return JSON_MAPPER.readValue(json, type);
    }

    @SneakyThrows
    public static <T> T toObject(String json, TypeReference<T> type) {
        return JSON_MAPPER.readValue(json, type);
    }

    @SneakyThrows
    public static <V> Map<String, V> toMap(String json, Class<V> type) {
        var mapType = JSON_MAPPER.getTypeFactory().constructMapType(Map.class, String.class, type);
        return JSON_MAPPER.readValue(json, mapType);
    }

    @SneakyThrows
    public static <V> Map<String, V> toMap(String json, TypeReference<V> type) {
        var typeFactory = JSON_MAPPER.getTypeFactory();
        var mapType = typeFactory.constructMapType(Map.class, typeFactory.constructType(String.class), typeFactory.constructType(type));
        return JSON_MAPPER.readValue(json, mapType);
    }

    @SneakyThrows
    public static <E> List<E> toList(String json, Class<E> type) {
        var collectionType = JSON_MAPPER.getTypeFactory().constructCollectionType(List.class, type);
        return JSON_MAPPER.readValue(json, collectionType);
    }

    @SneakyThrows
    public static <E> List<E> toList(String json, TypeReference<E> type) {
        var typeFactory = JSON_MAPPER.getTypeFactory();
        var collectionType = typeFactory.constructCollectionType(List.class, typeFactory.constructType(type));
        return JSON_MAPPER.readValue(json, collectionType);
    }

}