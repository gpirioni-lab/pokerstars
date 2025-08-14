package ig;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

public class d extends c {
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public Integer f38736c;

    @NonNull
    public Map<String, Object> e() {
        HashMap hashMap = new HashMap();
        Integer num = this.f38736c;
        if (num != null) {
            hashMap.put("backgroundIndex", num);
        }
        return hashMap;
    }

    @NonNull
    public String h() {
        return "iglu:com.snowplowanalytics.snowplow/application_background/jsonschema/1-0-0";
    }

    @NonNull
    public d i(@Nullable Integer num) {
        this.f38736c = num;
        return this;
    }
}
