package s9;

import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import r7.a;
import u7.b;
import u7.c;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Ls9/t0;", "", "", "jwt", "a", "b", "Ljava/lang/String;", "TAG", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class t0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final t0 f27945a = new t0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f27946b = "TokenUtils";

    private t0() {
    }

    public final String a(String str) {
        String[] strArr;
        List O0;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        c cVar = c.f17176a;
        cVar.c(f27946b, b.LOGIN, "getConsumerUserId: Getting original consumerId from jwt: " + cVar.m(str));
        Integer num = null;
        if (str == null || (O0 = s.O0(str, new String[]{"."}, false, 0, 6, (Object) null)) == null) {
            strArr = null;
        } else {
            strArr = (String[]) O0.toArray(new String[0]);
        }
        if (strArr != null) {
            num = Integer.valueOf(strArr.length);
        }
        if (num.intValue() < 3) {
            return "";
        }
        try {
            return new JSONObject(new String(Base64.decode(strArr[1], 0), StandardCharsets.UTF_8)).optString("sub");
        } catch (Exception e10) {
            c.f17176a.e(f27946b, a.ERR_00000141, "getConsumerUserId: Exception while getting Consumer User ID.", e10);
            return "";
        }
    }

    public final String b(String str) {
        String[] strArr;
        List O0;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        c cVar = c.f17176a;
        cVar.c(f27946b, b.LOGIN, "Getting original consumerId from jwt: " + cVar.m(str));
        Integer num = null;
        if (str == null || (O0 = s.O0(str, new String[]{"."}, false, 0, 6, (Object) null)) == null) {
            strArr = null;
        } else {
            strArr = (String[]) O0.toArray(new String[0]);
        }
        if (strArr != null) {
            num = Integer.valueOf(strArr.length);
        }
        if (num.intValue() < 3) {
            return "";
        }
        try {
            JSONObject optJSONObject = new JSONObject(new String(Base64.decode(strArr[1], 0), StandardCharsets.UTF_8)).optJSONObject("lp.ext");
            if (optJSONObject != null) {
                return optJSONObject.optString("sub");
            }
        } catch (Exception e10) {
            c.f17176a.e(f27946b, a.ERR_000000BA, "Exception while getting original consumer ID from JWT.", e10);
        }
        return "";
    }
}
