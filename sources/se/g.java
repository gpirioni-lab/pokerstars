package se;

import com.google.gson.JsonObject;
import com.pokerstars.mf.a1;
import com.pokerstars.mpsrv.Error;
import java.util.Map;

public final /* synthetic */ class g implements a1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Map f28201a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JsonObject f28202b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f28203c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f28204d;

    public /* synthetic */ g(Map map, JsonObject jsonObject, String str, int i10) {
        this.f28201a = map;
        this.f28202b = jsonObject;
        this.f28203c = str;
        this.f28204d = i10;
    }

    public final void a(Object obj, Object obj2, Error error) {
        r0.n1(this.f28201a, this.f28202b, this.f28203c, this.f28204d, obj, obj2, error);
    }
}
