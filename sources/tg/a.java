package tg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

public interface a {
    long a();

    void b(@NonNull Map<String, Object> map);

    void c(@NonNull Map map, @NonNull Boolean bool, @Nullable String str, @Nullable String str2);

    void d(@NonNull String str, @Nullable String str2);

    @NonNull
    Map getMap();

    @NonNull
    String toString();
}
