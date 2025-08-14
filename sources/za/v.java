package za;

import gb.e3;
import gb.f3;
import java.util.ArrayList;
import o7.e;

public final /* synthetic */ class v implements e.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f29008a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f29009b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f3 f29010c;

    public /* synthetic */ v(w wVar, ArrayList arrayList, f3 f3Var) {
        this.f29008a = wVar;
        this.f29009b = arrayList;
        this.f29010c = f3Var;
    }

    public final void onResult(Object obj) {
        this.f29008a.d(this.f29009b, this.f29010c, (e3) obj);
    }
}
