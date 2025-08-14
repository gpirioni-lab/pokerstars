package ta;

import com.liveperson.api.response.model.i;
import gb.a4;
import java.util.concurrent.atomic.AtomicBoolean;
import o7.e;

public final /* synthetic */ class a implements e.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f28336a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i f28337b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ i f28338c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f28339d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f28340e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f28341f;

    public /* synthetic */ a(String str, i iVar, i iVar2, String str2, String str3, AtomicBoolean atomicBoolean) {
        this.f28336a = str;
        this.f28337b = iVar;
        this.f28338c = iVar2;
        this.f28339d = str2;
        this.f28340e = str3;
        this.f28341f = atomicBoolean;
    }

    public final void onResult(Object obj) {
        c.i(this.f28336a, this.f28337b, this.f28338c, this.f28339d, this.f28340e, this.f28341f, (a4) obj);
    }
}
