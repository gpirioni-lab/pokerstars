package ig;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

public class g extends c {
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public Integer f38739c;

    @NonNull
    public Map<String, Object> e() {
        HashMap hashMap = new HashMap();
        Integer num = this.f38739c;
        if (num != null) {
            hashMap.put("foregroundIndex", num);
        }
        return hashMap;
    }

    @NonNull
    public String h() {
        return "iglu:com.snowplowanalytics.snowplow/application_foreground/jsonschema/1-0-0";
    }

    @NonNull
    public g i(@Nullable Integer num) {
        this.f38739c = num;
        return this;
    }
}
