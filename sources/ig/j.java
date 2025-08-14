package ig;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.HashMap;
import java.util.Map;
import rg.d;

public class j extends c {

    /* renamed from: c  reason: collision with root package name */
    private final String f38755c;

    /* renamed from: d  reason: collision with root package name */
    private final String f38756d;

    /* renamed from: e  reason: collision with root package name */
    private final Throwable f38757e;

    public j(@NonNull String str, @NonNull String str2, @Nullable Throwable th2) {
        this.f38755c = str;
        this.f38756d = str2;
        this.f38757e = th2;
    }

    private String i(String str, int i10) {
        if (str == null) {
            return null;
        }
        return str.substring(0, Math.min(str.length(), i10));
    }

    @NonNull
    public Map<String, Object> e() {
        String i10 = i(this.f38756d, 2048);
        if (i10 == null || i10.isEmpty()) {
            i10 = "Empty message found";
        }
        HashMap hashMap = new HashMap();
        hashMap.put("className", this.f38755c);
        hashMap.put(WebComponentsConstants.StarsWebConstants.MESSAGE, i10);
        Throwable th2 = this.f38757e;
        if (th2 != null) {
            String i11 = i(d.o(th2), 8192);
            String i12 = i(this.f38757e.getClass().getName(), 1024);
            hashMap.put("stackTrace", i11);
            hashMap.put("exceptionName", i12);
        }
        return hashMap;
    }

    @NonNull
    public String h() {
        return "iglu:com.snowplowanalytics.snowplow/diagnostic_error/jsonschema/1-0-0";
    }
}
