package androidx.room;

import java.util.List;

public final /* synthetic */ class d0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e0 f6598a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f6599b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f6600c;

    public /* synthetic */ d0(e0 e0Var, String str, List list) {
        this.f6598a = e0Var;
        this.f6599b = str;
        this.f6600c = list;
    }

    public final void run() {
        e0.X(this.f6598a, this.f6599b, this.f6600c);
    }
}
