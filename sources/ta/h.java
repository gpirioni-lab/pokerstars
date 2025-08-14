package ta;

import com.liveperson.messaging.background.d;
import gb.i1;
import java.util.List;
import o7.e;

public final /* synthetic */ class h implements e.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f28369a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f28370b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f28371c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ i1 f28372d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f28373e;

    public /* synthetic */ h(d dVar, List list, int i10, i1 i1Var, String str) {
        this.f28369a = dVar;
        this.f28370b = list;
        this.f28371c = i10;
        this.f28372d = i1Var;
        this.f28373e = str;
    }

    public final void onResult(Object obj) {
        this.f28369a.X(this.f28370b, this.f28371c, this.f28372d, this.f28373e, (Integer) obj);
    }
}
