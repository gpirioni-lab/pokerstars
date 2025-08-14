package s8;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import sk.t;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0014\u0010\u0003\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002*\u0004\u0018\u00010\u0000\"\u0015\u0010\b\u001a\u00020\u0005*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lokhttp3/Response;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "a", "", "", "b", "(Ljava/lang/Throwable;)Z", "isTokenExpired", "infra_release"}, k = 2, mv = {1, 6, 0})
public final class d {
    public static final Exception a(Response response) {
        String str = null;
        if (response == null) {
            return new Exception("On Response Error : no Response");
        }
        int code = response.code();
        boolean z10 = false;
        if (200 <= code && code < 400) {
            z10 = true;
        }
        if (z10) {
            return null;
        }
        int code2 = response.code();
        ResponseBody body = response.body();
        if (body != null) {
            str = body.string();
        }
        return new a(code2, str);
    }

    public static final boolean b(@NotNull Throwable th2) {
        a aVar;
        boolean z10;
        String a10;
        Object obj;
        Boolean bool = null;
        if (th2 instanceof a) {
            aVar = (a) th2;
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return false;
        }
        if (aVar.b() == 401) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            aVar = null;
        }
        if (aVar == null || (a10 = aVar.a()) == null) {
            return false;
        }
        try {
            t.a aVar2 = t.f39789b;
            a aVar3 = (a) th2;
            obj = t.b(Boolean.valueOf(Intrinsics.a(new JSONObject(a10).optString("code"), "0005")));
        } catch (Throwable th3) {
            t.a aVar4 = t.f39789b;
            obj = t.b(u.a(th3));
        }
        if (!t.g(obj)) {
            bool = obj;
        }
        Boolean bool2 = bool;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        return false;
    }
}
