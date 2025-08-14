package hg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;

public class b extends tg.b {

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, Object> f38686c;

    public b(boolean z10) {
        super("iglu:com.snowplowanalytics.mobile/application_lifecycle/jsonschema/1-0-0");
        HashMap<String, Object> hashMap = new HashMap<>();
        this.f38686c = hashMap;
        hashMap.put("isVisible", Boolean.valueOf(z10));
        b(hashMap);
    }

    @NonNull
    public b e(@Nullable Integer num) {
        if (num != null) {
            this.f38686c.put("index", num);
        }
        b(this.f38686c);
        return this;
    }
}
