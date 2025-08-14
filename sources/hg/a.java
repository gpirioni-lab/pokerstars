package hg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.HashMap;
import tg.b;

public class a extends b {

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, Object> f38685c;

    public a(@NonNull String str) {
        super("iglu:com.snowplowanalytics.mobile/deep_link/jsonschema/1-0-0");
        HashMap<String, Object> hashMap = new HashMap<>();
        this.f38685c = hashMap;
        hashMap.put(ImagesContract.URL, str);
        b(hashMap);
    }

    @Nullable
    public String e() {
        return (String) this.f38685c.get("referrer");
    }

    @Nullable
    public String f() {
        return (String) this.f38685c.get(ImagesContract.URL);
    }

    @NonNull
    public a g(@Nullable String str) {
        if (str != null) {
            this.f38685c.put("referrer", str);
        }
        b(this.f38685c);
        return this;
    }
}
