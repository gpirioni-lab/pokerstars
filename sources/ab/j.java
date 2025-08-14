package ab;

import java.util.List;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f19035a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f19036b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f19037c;

    public /* synthetic */ j(k kVar, String str, List list) {
        this.f19035a = kVar;
        this.f19036b = str;
        this.f19037c = list;
    }

    public final void run() {
        this.f19035a.h(this.f19036b, this.f19037c);
    }
}
