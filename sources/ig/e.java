package ig;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.HashMap;
import java.util.Map;

public class e extends c {
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public String f38737c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final String f38738d;

    @NonNull
    public Map<String, Object> e() {
        HashMap hashMap = new HashMap();
        hashMap.put(ImagesContract.URL, this.f38738d);
        String str = this.f38737c;
        if (str != null) {
            hashMap.put("referrer", str);
        }
        return hashMap;
    }

    @NonNull
    public String h() {
        return "iglu:com.snowplowanalytics.mobile/deep_link_received/jsonschema/1-0-0";
    }
}
