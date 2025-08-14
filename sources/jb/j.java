package jb;

import java.util.ArrayList;
import java.util.List;
import jb.k;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.a f26276a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f26277b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f26278c;

    public /* synthetic */ j(k.a aVar, ArrayList arrayList, List list) {
        this.f26276a = aVar;
        this.f26277b = arrayList;
        this.f26278c = list;
    }

    public final void run() {
        this.f26276a.d(this.f26277b, this.f26278c);
    }
}
