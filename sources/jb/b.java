package jb;

import gb.f3;
import java.util.ArrayList;
import java.util.HashMap;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f26253a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f3 f26254b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f26255c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ HashMap f26256d;

    public /* synthetic */ b(k kVar, f3 f3Var, ArrayList arrayList, HashMap hashMap) {
        this.f26253a = kVar;
        this.f26254b = f3Var;
        this.f26255c = arrayList;
        this.f26256d = hashMap;
    }

    public final void run() {
        this.f26253a.H(this.f26254b, this.f26255c, this.f26256d);
    }
}
